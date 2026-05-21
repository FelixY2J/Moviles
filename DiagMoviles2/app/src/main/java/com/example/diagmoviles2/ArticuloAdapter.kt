package com.example.diagmoviles2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ArticuloAdapter(private var lista: List<Articulo>) : RecyclerView.Adapter<ArticuloAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nombre: TextView = view.findViewById(android.R.id.text1)
        val detalles: TextView = view.findViewById(android.R.id.text2)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Usaremos un layout simple de Android para no complicar con más XMLs
        val view = LayoutInflater.from(parent.context).inflate(android.R.layout.simple_list_item_2, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]
        holder.nombre.text = item.nombre
        holder.detalles.text = "ID: ${item.id} | Stock: ${item.stock} | $${item.precio}"
    }

    override fun getItemCount() = lista.size

    fun actualizarLista(nuevaLista: List<Articulo>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}