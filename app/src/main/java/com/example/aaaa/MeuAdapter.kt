package com.example.aaaa

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MeuAdapter(private val lista: List<ItemDados>) : RecyclerView.Adapter<MeuAdapter.MeuViewHolder>() {

    // O ViewHolder "segura" o TextView para não precisar procurar toda hora
    class MeuViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val campoTexto: TextView = view.findViewById(R.id.tv_nome)
    }

    // Infla o layout de uma linha (item_lista.xml)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MeuViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_lista, parent, false)
        return MeuViewHolder(view)
    }

    // Põe o texto da lista no TextView
    override fun onBindViewHolder(holder: MeuViewHolder, position: Int) {
        holder.campoTexto.text = lista[position].nome
    }

    // Diz quantos itens existem
    override fun getItemCount(): Int = lista.size
}