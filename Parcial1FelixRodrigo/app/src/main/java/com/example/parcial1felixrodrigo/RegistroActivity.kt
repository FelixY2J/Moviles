package com.example.parcial1felixrodrigo

import android.app.DatePickerDialog
import android.app.TimePickerDialog // Nuevo import para la hora
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class RegistroActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val etFechaHora = findViewById<EditText>(R.id.etFechaCita)
        val btnAgendar = findViewById<Button>(R.id.btnAgendar)

        etFechaHora.setOnClickListener {
            val calendar = Calendar.getInstance()

            // 1. Selector de Fecha
            val datePicker = DatePickerDialog(
                this,
                { _, year, month, day ->
                    val fechaSeleccionada = "$day/${month + 1}/$year"

                    // 2. Al terminar la fecha, abrimos el Selector de Hora
                    val timePicker = TimePickerDialog(
                        this,
                        { _, hour, minute ->
                            // Formatear minutos para que siempre tengan dos dígitos (ej. 09 en lugar de 9)
                            val horaFormateada = String.format("%02d:%02d", hour, minute)
                            etFechaHora.setText("$fechaSeleccionada - $horaFormateada")
                        },
                        calendar.get(Calendar.HOUR_OF_DAY),
                        calendar.get(Calendar.MINUTE),
                        false // true para formato 24h, false para AM/PM
                    )
                    timePicker.show()
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }

        btnAgendar.setOnClickListener {
            val contenido = etFechaHora.text.toString()
            if (contenido.isNotEmpty()) {
                Toast.makeText(this, "Cita agendada: $contenido", Toast.LENGTH_LONG).show()
            } else {
                etFechaHora.error = "Selecciona fecha y hora"
            }
        }
    }
}