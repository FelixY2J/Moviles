package com.example.sensores

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnProximidad: Button
    private lateinit var btnAcelerometro: Button
    private lateinit var btnGiroscopio: Button
    private lateinit var btnMagnetico: Button
    private lateinit var btnLuz: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnProximidad = findViewById(R.id.btnProximidad)
        btnAcelerometro = findViewById(R.id.btnAcelerometro)
        btnGiroscopio = findViewById(R.id.btnGiroscopio)
        btnMagnetico = findViewById(R.id.btnMagnetico)
        btnLuz = findViewById(R.id.btnLuz)

        btnProximidad.setOnClickListener {
            abrirSensor("proximidad")
        }

        btnAcelerometro.setOnClickListener {
            abrirSensor("acelerometro")
        }

        btnGiroscopio.setOnClickListener {
            abrirSensor("giroscopio")
        }

        btnMagnetico.setOnClickListener {
            abrirSensor("magnetico")
        }

        btnLuz.setOnClickListener {
            abrirSensor("luz")
        }
    }

    private fun abrirSensor(tipo: String) {
        val intent = Intent(this, SensorActivity::class.java)
        intent.putExtra("sensor", tipo)
        startActivity(intent)
    }
}

