package com.example.disfraz

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import java.io.Serializable

data class Disfraz(
    val nombre: String,
    val domicilio: String,
    val producto: String,
    val talla: String,
    val telefono: String
) : Serializable


class PedidoActivity : AppCompatActivity() {

    private lateinit var nombre: EditText
    private lateinit var domicilio: EditText
    private lateinit var producto: Spinner
    private lateinit var talla: Spinner
    private lateinit var telefono: EditText
    private lateinit var btnRegistrar: Button
    private lateinit var btnCancelar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pedido)

        nombre = findViewById(R.id.txtNombre)
        domicilio = findViewById(R.id.txtDomicilio)
        producto = findViewById(R.id.spinnerProducto)
        talla = findViewById(R.id.spinnerTalla)
        telefono = findViewById(R.id.txtTelefono)
        btnRegistrar = findViewById(R.id.btnRegistrar)
        btnCancelar = findViewById(R.id.btnCancelar)

        val productos = arrayOf("Esqueleto", "Fantasma", "Zombie", "Godzilla", "Carlos Salinas")
        val tallas = arrayOf("Chico", "Mediano", "Grande" , "Extra Grande")

        producto.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, productos)
        talla.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, tallas)

        btnRegistrar.setOnClickListener {
            val pedidoString = "${nombre.text}|${domicilio.text}|${producto.selectedItem}|${talla.selectedItem}|${telefono.text}"

            val prefs = getSharedPreferences("pedidos_pref", MODE_PRIVATE)
            val editor = prefs.edit()

            // Obtener los pedidos actuales
            val pedidos = prefs.getStringSet("lista_pedidos", mutableSetOf())!!.toMutableSet()

            // Agregar el nuevo pedido
            pedidos.add(pedidoString)

            // Guardar nuevamente
            editor.putStringSet("lista_pedidos", pedidos)
            editor.apply()

            val intent = Intent(this, MisComprasActivity::class.java)
            intent.putExtra("pedido_actual", pedidoString)
            startActivity(intent)
        }


        btnCancelar.setOnClickListener {
            finish()
        }
    }
}
