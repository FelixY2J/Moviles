package com.example.tienda

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class InvoiceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_invoice)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val btnGenerar = findViewById<Button>(R.id.btnGenerarFactura)

        btnGenerar.setOnClickListener {
            finish() // Regresa a MainActivity
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}