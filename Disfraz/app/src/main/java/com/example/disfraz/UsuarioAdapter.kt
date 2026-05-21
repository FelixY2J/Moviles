package com.example.disfraz

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class UsuarioAdapter(context: Context, usuarios: List<Usuario>) :
    ArrayAdapter<Usuario>(context, 0, usuarios) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_usuario, parent, false)

        val usuario = getItem(position)
        val txt = vista.findViewById<TextView>(R.id.txtNombreUsuario)

        if (usuario != null) {
            txt.text = usuario.nombre
        }

        return vista
    }
}
