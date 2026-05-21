package com.example.disfraz

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class ProductoAdapter(context: Context, productos: List<Producto>) :
    ArrayAdapter<Producto>(context, 0, productos) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_producto, parent, false)

        val producto = getItem(position)
        val img = vista.findViewById<ImageView>(R.id.imgProducto)
        val txt = vista.findViewById<TextView>(R.id.txtNombreProducto)

        if (producto != null) {
            txt.text = producto.nombre
            img.setImageResource(producto.imagenResId)
        }

        return vista
    }
}
