package com.example.manejodesensores

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SensorActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var giroscopio: Sensor

    private lateinit var txtSensor: TextView
    private lateinit var txtValor: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensor)

        txtSensor = findViewById(R.id.txtSensor)
        txtValor = findViewById(R.id.txtValor)

        txtSensor.text = "Sensor Giroscopio"

        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        // Acceso directo al sensor de giroscopio
        giroscopio = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)!!
    }

    override fun onResume() {
        super.onResume()
        // Registro directo sin verificaciones
        sensorManager.registerListener(this, giroscopio, SensorManager.SENSOR_DELAY_NORMAL)
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent) {
        // Se asume que event y sus valores existen
        val x = String.format("%.2f", event.values[0])
        val y = String.format("%.2f", event.values[1])
        val z = String.format("%.2f", event.values[2])

        txtValor.text = """
            X: $x
            Y: $y
            Z: $z
        """.trimIndent()
    }

    override fun onAccuracyChanged(sensor: Sensor, accuracy: Int) {}
}