package com.example.aaaa

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class MeuAdapter(private val lista: List<ItemDados>) : RecyclerView.Adapter<MeuAdapter.MeuViewHolder>() {

    // 1. O ViewHolder: Ele "segura" a View e encontra os IDs internos.
    // Isso evita que o Android precise rodar o findViewById centenas de vezes.
    class MeuViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val campoTexto: TextView = view.findViewById(R.id.tv_nome)
    }

    // 2. onCreateViewHolder: É chamado para criar a "peça de Lego" (o layout de uma linha).
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MeuViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_lista, parent, false)
        return MeuViewHolder(view)
    }

    // 3. onBindViewHolder: É onde a mágica acontece.
    // Ele liga os dados da sua lista à posição correta na tela.
    override fun onBindViewHolder(holder: MeuViewHolder, position: Int) {
        println("DEBUG: Reciclando/Vinculando a posição $position")
        val itemAtual = lista[position]
        holder.campoTexto.text = itemAtual.nome

        // CONFIGURAÇÃO DO CLIQUE COM MICROINTERAÇÃO
        holder.itemView.setOnClickListener { view ->
            // Efeito visual de escala (diminui e volta ao normal)
            view.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).withEndAction {
                view.animate().scaleX(1f).scaleY(1f).setDuration(100).start()

                // Exibe o balão de aviso (Toast)
                Toast.makeText(
                    holder.itemView.context,
                    "Ação para: ${itemAtual.nome}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    // 4. getItemCount: Informa ao RecyclerView quantos itens existem na lista.
    override fun getItemCount(): Int = lista.size
}