package com.example.diagmoviles2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    lateinit var botonInicio: Button
    lateinit var botonSalir: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        botonInicio = findViewById(R.id.botonInicio)
        botonSalir = findViewById(R.id.botonSalir)

        botonInicio.setOnClickListener {
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
        }

        botonSalir.setOnClickListener {
            finish()
        }
    }
}

