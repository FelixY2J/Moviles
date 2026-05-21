package com.example.disfraz

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class NosotrosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nosotros) // Ensure this points to your XML layout

        // Get references to the TextViews and Button
        val txtDescripcion = findViewById<TextView>(R.id.txtDescripcion)
        val txtInfoAdicional = findViewById<TextView>(R.id.txtInfoAdicional)

        // Set initial text (this could also come from a resource file)
        txtDescripcion.text = "Somos una tienda fiestas y eventos."
        txtInfoAdicional.text = "Visítanos en nuestra tienda o compra en linea."
    }
}

