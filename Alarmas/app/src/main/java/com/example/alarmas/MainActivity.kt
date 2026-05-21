package com.example.alarmas // <--- VERIFICA QUE SEA TU PAQUETE REAL

import android.app.AlarmManager
import android.app.PendingIntent
import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class MainActivity : AppCompatActivity() {

    // Componentes de la interfaz
    private lateinit var tvSelectedTime: TextView
    private lateinit var etMinutes: EditText
    private lateinit var layoutHoraFija: LinearLayout
    private lateinit var layoutCronometro: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Inicializar Vistas y Layouts
        tvSelectedTime = findViewById(R.id.tvSelectedTime)
        etMinutes = findViewById(R.id.etMinutes)
        layoutHoraFija = findViewById(R.id.layoutHoraFija)
        layoutCronometro = findViewById(R.id.layoutCronometro)

        // 2. Solicitar permiso de notificaciones (Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 101)
        }

        // 3. Lógica: Botón Seleccionar Hora
        findViewById<Button>(R.id.btnTimePicker).setOnClickListener {
            val calendar = Calendar.getInstance()
            TimePickerDialog(this, { _, hour, minute ->
                val targetCal = Calendar.getInstance().apply {
                    set(Calendar.HOUR_OF_DAY, hour)
                    set(Calendar.MINUTE, minute)
                    set(Calendar.SECOND, 0)
                }

                if (targetCal.before(Calendar.getInstance())) {
                    targetCal.add(Calendar.DATE, 1)
                }

                programarAlarma(targetCal.timeInMillis, "Alarma activada, acción")
                tvSelectedTime.text = "Programada para: %02d:%02d".format(hour, minute)
            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true).show()
        }

        // 4. Lógica: Botón Iniciar Cronómetro
        findViewById<Button>(R.id.btnSetTimer).setOnClickListener {
            val minsStr = etMinutes.text.toString()
            if (minsStr.isNotEmpty()) {
                val triggerTime = System.currentTimeMillis() + (minsStr.toLong() * 60 * 1000)
                programarAlarma(triggerTime, "¡Tiempo cumplido ($minsStr min)!")
                Toast.makeText(this, "Cronómetro iniciado", Toast.LENGTH_SHORT).show()
            } else {
                etMinutes.error = "Ingresa los minutos"
            }
        }
    }

    // --- MANEJO DEL MENÚ OVERFLOW ---

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        // Infla el archivo res/menu/main_menu.xml
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_hora_fija -> {
                layoutHoraFija.visibility = View.VISIBLE
                layoutCronometro.visibility = View.GONE
                supportActionBar?.title = "Alarma por Hora"
                return true
            }
            R.id.nav_cronometro -> {
                layoutHoraFija.visibility = View.GONE
                layoutCronometro.visibility = View.VISIBLE
                supportActionBar?.title = "Cronómetro"
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }

    // --- LÓGICA CORE DE ALARMAS ---

    private fun programarAlarma(timeInMillis: Long, mensaje: String) {
        val alarmManager = getSystemService(Context.ALARM_SERVICE) as AlarmManager

        // Verificación de seguridad para Alarmas Exactas (Android 12+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (!alarmManager.canScheduleExactAlarms()) {
                Toast.makeText(this, "Permite 'Alarmas y recordatorios'", Toast.LENGTH_LONG).show()
                val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                    data = Uri.fromParts("package", packageName, null)
                }
                startActivity(intent)
                return
            }
        }

        val intent = Intent(this, AlarmReceiver::class.java).apply {
            putExtra("EXTRA_MSG", mensaje)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            this,
            mensaje.hashCode(), // ID único para no sobrescribir alarmas
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Programación exacta
        alarmManager.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            timeInMillis,
            pendingIntent
        )
    }
}