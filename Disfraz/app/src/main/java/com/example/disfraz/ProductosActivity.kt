package com.example.disfraz

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProductosActivity : AppCompatActivity() {

    private val productos = listOf(
        Producto("Esqueleto", "Una estructura ósea. \n Tallas: S, M, L. $400", R.drawable.esqueleto),
        Producto("Fantasma", "Es una sábana con 2 ojitos. \n Tallas: S, M, L. $150", R.drawable.fantasma),
        Producto("Zombie", "Aspecto hiperrealista. \n Tallas: S, M, L. $700", R.drawable.zombie),
        Producto("Godzilla", "Resultado de las pruebas. \n Tallas: S, M, L. $1500", R.drawable.godzilla),
        Producto("Carlos Salinas", "AAAAAAAHH!!!. \n Tallas: S, M, L. $666", R.drawable.salinas)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_productos)

        val listView = findViewById<ListView>(R.id.listaProductos)

        val adapter = ProductoAdapter(this, productos)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, productos[position].descripcion, Toast.LENGTH_LONG).show()
        }
    }
}

