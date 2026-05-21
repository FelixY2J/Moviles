package com.example.diagmoviles2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MenuActivity : ComponentActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var spinner: Spinner
    private lateinit var adapter: ArticuloAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        recyclerView = findViewById(R.id.recyclerViewArticulos)
        spinner = findViewById(R.id.spinnerOpciones)

        recyclerView.layoutManager = LinearLayoutManager(this)
        // Inicializamos con la lista actual del repositorio
        adapter = ArticuloAdapter(Repositorio.obtenerTodos())
        recyclerView.adapter = adapter

        configurarSpinner()
    }

    override fun onResume() {
        super.onResume()
        // Refrescamos la lista al volver de agregar/editar/eliminar
        adapter.actualizarLista(Repositorio.obtenerTodos())
    }

    private fun configurarSpinner() {
        val opciones = arrayOf("Seleccionar acción...", "Agregar", "Editar", "Eliminar")
        val adaptadorSpinner = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, opciones)
        spinner.adapter = adaptadorSpinner

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val intent = when (position) {
                    1 -> Intent(this@MenuActivity, AgregarArticuloActivity::class.java)
                    2 -> Intent(this@MenuActivity, EditarArticuloActivity::class.java)
                    3 -> Intent(this@MenuActivity, EliminarArticuloActivity::class.java)
                    else -> null
                }

                if (intent != null) {
                    startActivity(intent)
                    spinner.setSelection(0) // Resetear spinner
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }
}