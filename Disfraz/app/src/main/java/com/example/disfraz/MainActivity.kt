package com.example.disfraz

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var contrasena: EditText
    private lateinit var btnIngresar: Button
    private lateinit var btnLimpiar: Button
    private lateinit var spinnerUsuarios: Spinner
    private val PREFS_NAME = "LoginPrefs"

    // Lista de usuarios con su nombre y contraseña
    private val usuarios = listOf(
        Usuario("Rodrigo", "12345"),
        Usuario("Pablo", "12345"),
        Usuario("Mariana", "12345"),
        Usuario("Sofia", "12345"),
        Usuario("Juan", "12345")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias a los elementos del layout
        spinnerUsuarios = findViewById(R.id.listaUsers)
        contrasena = findViewById(R.id.txtContrasena)
        btnIngresar = findViewById(R.id.btnIngresar)
        btnLimpiar = findViewById(R.id.btnLimpiar)

        // Adaptador para el Spinner
        val nombresUsuarios = usuarios.map { it.nombre }
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombresUsuarios)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerUsuarios.adapter = adapter

        // Botón para limpiar el campo de contraseña
        btnLimpiar.setOnClickListener {
            contrasena.text.clear()
        }

        // Botón para iniciar sesión
        btnIngresar.setOnClickListener {
            val usuarioSeleccionado = spinnerUsuarios.selectedItem.toString()
            val contrasenaIngresada = contrasena.text.toString()

            // Buscar el usuario en la lista
            val usuario = usuarios.find { it.nombre == usuarioSeleccionado }

            // Validación de usuario y contraseña
            if (usuario != null && usuario.contrasena == contrasenaIngresada) {
                val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit()
                prefs.putString("usuario", usuarioSeleccionado)
                prefs.putString("contrasena", contrasenaIngresada)
                prefs.apply()

                // Redirigir al menú principal
                val intent = Intent(this, MenuActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
