package com.example.parcial1felixrodrigo

import android.Manifest
import android.app.*
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() { // Cambiado a AppCompatActivity

    private lateinit var miSolicitud: Solicitud
    private val NOTIFICATION_PERMISSION_CODE = 123

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_solicitud)

        // Pedir permisos al iniciar
        revisarPermisosNotificacion()

        // Referencias de la UI
        val etCurp = findViewById<EditText>(R.id.etCurp)
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etApellidos = findViewById<EditText>(R.id.etApellidos)
        val etDomicilio = findViewById<EditText>(R.id.etDomicilio)
        val etIngreso = findViewById<EditText>(R.id.etIngreso)
        val spinnerBecas = findViewById<Spinner>(R.id.spinnerBecas)
        val btnValidar = findViewById<Button>(R.id.btnValidar)
        val btnLimpiar = findViewById<Button>(R.id.btnLimpiar)

        // Configuración Spinner
        val opcionesBecas = arrayOf("Beca institucional", "Beca estatal", "Beca federal")
        spinnerBecas.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, opcionesBecas)

        // Evento Validar
        btnValidar.setOnClickListener {
            if (validarCampos(etCurp, etNombre, etApellidos, etDomicilio, etIngreso)) {

                miSolicitud = Solicitud(
                    curp = etCurp.text.toString().trim().uppercase(),
                    nombre = etNombre.text.toString().trim(),
                    apellidos = etApellidos.text.toString().trim(),
                    domicilio = etDomicilio.text.toString().trim(),
                    cantidadIngreso = etIngreso.text.toString().toDouble()
                )

                val resultado = miSolicitud.validarIngreso()
                val seleccionUsuario = spinnerBecas.selectedItem.toString()

                if (resultado && miSolicitud.tipoBeca == seleccionUsuario) {
                    Toast.makeText(this, "Aceptado para: ${miSolicitud.tipoBeca}", Toast.LENGTH_LONG).show()
                    // LANZAR NOTIFICACIÓN SI ES APTO
                    enviarNotificacion()
                } else {
                    val msj = if (!resultado) "No califica por monto"
                    else "Le corresponde: ${miSolicitud.tipoBeca}"
                    Toast.makeText(this, msj, Toast.LENGTH_LONG).show()
                }
            }
        }

        btnLimpiar.setOnClickListener {
            listOf(etCurp, etNombre, etApellidos, etDomicilio, etIngreso).forEach { it.text.clear() }
            spinnerBecas.setSelection(0)
        }
    }

    private fun enviarNotificacion() {
        val channelId = "becas_channel"
        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "Becas", NotificationManager.IMPORTANCE_DEFAULT)
            notificationManager.createNotificationChannel(channel)
        }

        val intentRegistro = Intent(this, RegistroActivity::class.java)
        val pendingRegistro = PendingIntent.getActivity(this, 0, intentRegistro, PendingIntent.FLAG_IMMUTABLE)

        val intentInformes = Intent(this, InformesActivity::class.java)
        val pendingInformes = PendingIntent.getActivity(this, 1, intentInformes, PendingIntent.FLAG_IMMUTABLE)

        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("¡Eres apto para la beca!")
            .setContentText("Selecciona una opción para continuar")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .addAction(android.R.drawable.ic_menu_edit, "Registro", pendingRegistro)
            .addAction(android.R.drawable.ic_dialog_info, "Informes", pendingInformes)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(1, notification)
    }

    private fun validarCampos(vararg campos: EditText): Boolean {
        var todosValidos = true
        for (campo in campos) {
            if (campo.text.toString().trim().isEmpty()) {
                campo.error = "Este campo es obligatorio"
                todosValidos = false
            }
        }
        return todosValidos
    }

    private fun revisarPermisosNotificacion() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) !=
                PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), NOTIFICATION_PERMISSION_CODE)
            }
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == NOTIFICATION_PERMISSION_CODE) {
            if (!(grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED)) {
                Toast.makeText(this, "Las notificaciones están desactivadas", Toast.LENGTH_SHORT).show()
            }
        }
    }
}