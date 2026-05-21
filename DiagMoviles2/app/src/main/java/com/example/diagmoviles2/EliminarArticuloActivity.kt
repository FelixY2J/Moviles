package com.example.diagmoviles2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.appcompat.app.AppCompatActivity

class EliminarArticuloActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario_eliminar)

        val etId = findViewById<EditText>(R.id.etIdEliminar)
        val btnEliminar = findViewById<Button>(R.id.btnEliminar)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        btnEliminar.setOnClickListener {
            val id = etId.text.toString()
            if (id.isNotEmpty()) {
                if (Repositorio.eliminar(id)) {
                    Toast.makeText(this, "Eliminado correctamente", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "ID no encontrado", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Ingresa un ID", Toast.LENGTH_SHORT).show()
            }
        }

        btnRegresar.setOnClickListener { finish() }
    }
}