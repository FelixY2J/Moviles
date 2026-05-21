package com.example.parcial1felixrodrigo

import android.content.Intent
import android.os.Bundle
import android.provider.AlarmClock
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class InformesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_informes)

        val btnAlarma = findViewById<Button>(R.id.btnProgramarAlarma)

        btnAlarma.setOnClickListener {
            val intent = Intent(AlarmClock.ACTION_SET_ALARM).apply {
                putExtra(AlarmClock.EXTRA_MESSAGE, "Revisar trámite de Beca")
                putExtra(AlarmClock.EXTRA_HOUR, 9)
                putExtra(AlarmClock.EXTRA_MINUTES, 0)
                putExtra(AlarmClock.EXTRA_SKIP_UI, true)
            }

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
                Toast.makeText(this, "Alarma programada para las 9:00 AM", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "No se encontró una app de reloj", Toast.LENGTH_SHORT).show()
            }
        }
    }
}