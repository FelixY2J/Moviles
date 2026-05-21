package com.example.sensores

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SensorActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var sensor: Sensor? = null

    private lateinit var txtSensor: TextView
    private lateinit var txtValor: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sensor)

        txtSensor = findViewById(R.id.txtSensor)
        txtValor = findViewById(R.id.txtValor)

        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager

        val tipo = intent.getStringExtra("sensor") ?: ""

        when (tipo) {

            "proximidad" -> {
                txtSensor.text = "Sensor de Proximidad"
                sensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY)
            }

            "acelerometro" -> {
                txtSensor.text = "Sensor Acelerómetro"
                sensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
            }

            "giroscopio" -> {
                txtSensor.text = "Sensor Giroscopio"
                sensor = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
            }

            "magnetico" -> {
                txtSensor.text = "Sensor Magnético"
                sensor = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)
            }

            "luz" -> {
                txtSensor.text = "Sensor de Luz"
                sensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)
            }
        }

        if (sensor == null) {
            txtValor.text = "Sensor no disponible en este dispositivo"
        }
    }

    override fun onResume() {
        super.onResume()

        sensor?.also {
            sensorManager.registerListener(
                this,
                it,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        event?.let {

            val x = String.format("%.2f", it.values.getOrNull(0) ?: 0f)
            val y = String.format("%.2f", it.values.getOrNull(1) ?: 0f)
            val z = String.format("%.2f", it.values.getOrNull(2) ?: 0f)

            txtValor.text = """
            X: $x
            Y: $y
            Z: $z
        """.trimIndent()
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
