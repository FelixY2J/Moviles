package com.example.diagmoviles2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

class AgregarArticuloActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario_agregar)

        val etId = findViewById<EditText>(R.id.etId)
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etStock = findViewById<EditText>(R.id.etStock)
        val etPrecio = findViewById<EditText>(R.id.etPrecio)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        btnGuardar.setOnClickListener {

            val id = etId.text.toString().trim()
            val nombre = etNombre.text.toString().trim()
            val stockStr = etStock.text.toString().trim()
            val precioStr = etPrecio.text.toString().trim()

            // Convertimos de forma segura
            val stock = stockStr.toIntOrNull()
            val precio = precioStr.toDoubleOrNull()

            if (id.isNotEmpty() && nombre.isNotEmpty() && stock != null && precio != null) {

                val nuevoArticulo = Articulo(id, nombre, stock, precio)

                val mensaje = Repositorio.agregar(nuevoArticulo)

                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()

                // Solo cerramos si no hubo error
                if (!mensaje.contains("Error")) {
                    finish()
                }

            } else {
                Toast.makeText(
                    this,
                    "Verifica que todos los campos estén llenos y sean válidos",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        btnRegresar.setOnClickListener {
            finish()
        }
    }
}
