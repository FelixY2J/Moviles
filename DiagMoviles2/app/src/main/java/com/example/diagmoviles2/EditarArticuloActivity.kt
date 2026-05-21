package com.example.diagmoviles2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

class EditarArticuloActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario_editar)

        val etId = findViewById<EditText>(R.id.etId)
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etStock = findViewById<EditText>(R.id.etStock)
        val etPrecio = findViewById<EditText>(R.id.etPrecio)
        val btnActualizar = findViewById<Button>(R.id.btnGuardar)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        btnActualizar.setOnClickListener {

            val id = etId.text.toString().trim()
            val nombre = etNombre.text.toString().trim()
            val stock = etStock.text.toString().trim().toIntOrNull()
            val precio = etPrecio.text.toString().trim().toDoubleOrNull()

            if (id.isNotEmpty() && nombre.isNotEmpty() && stock != null && precio != null) {

                val articuloActualizado = Articulo(id, nombre, stock, precio)

                val actualizado = Repositorio.editar(articuloActualizado)

                if (actualizado) {
                    Toast.makeText(this, "Artículo actualizado correctamente", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Error: No existe un artículo con ese ID", Toast.LENGTH_SHORT).show()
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
