package com.example.disfraz

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MisComprasActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PedidoAdapter
    private val listaFormateada = mutableListOf<String>()
    private val pedidosOriginales = mutableListOf<String>() // datos reales con "|"
    private val prefs by lazy { getSharedPreferences("pedidos_pref", MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mis_compras)

        recyclerView = findViewById(R.id.recyclerPedidos)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val edtNumero = findViewById<EditText>(R.id.edtNumeroPedido)
        val btnEliminar = findViewById<Button>(R.id.btnEliminar)

        // Cargar pedidos
        val pedidosGuardados = prefs.getStringSet("lista_pedidos", emptySet())?.toMutableList() ?: mutableListOf()

        pedidosGuardados.forEach { pedido ->
            pedidosOriginales.add(pedido)
            val partes = pedido.split("|")
            if (partes.size == 5) {
                val texto = """
                    Nombre: ${partes[0]}
                    Domicilio: ${partes[1]}
                    Producto: ${partes[2]}
                    Talla: ${partes[3]}
                    Teléfono: ${partes[4]}
                """.trimIndent()
                listaFormateada.add(texto)
            }
        }

        adapter = PedidoAdapter(listaFormateada)
        recyclerView.adapter = adapter

        btnEliminar.setOnClickListener {
            val numTexto = edtNumero.text.toString()

            if (numTexto.isEmpty()) {
                Toast.makeText(this, "Ingresa un número de pedido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val index = numTexto.toIntOrNull()
            if (index == null || index < 1 || index > pedidosOriginales.size) {
                Toast.makeText(this, "Número de pedido inválido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Eliminar pedido (ajustamos -1 ya que mostramos desde 1)
            val realIndex = index - 1
            pedidosOriginales.removeAt(realIndex)
            listaFormateada.removeAt(realIndex)

            // Guardar cambios
            prefs.edit().putStringSet("lista_pedidos", pedidosOriginales.toSet()).apply()

            adapter.notifyDataSetChanged()
            edtNumero.text.clear()
            Toast.makeText(this, "Pedido eliminado", Toast.LENGTH_SHORT).show()
        }
    }
}