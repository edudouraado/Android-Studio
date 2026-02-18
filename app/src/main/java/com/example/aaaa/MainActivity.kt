package com.example.aaaa

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Acha o RecyclerView pelo ID correto do seu XML (rv_itens)
        val rv = findViewById<RecyclerView>(R.id.rv_itens)

        // Cria uma lista de "Item 1" até "Item 100"
        val listaDinamica = mutableListOf<ItemDados>()
        for (i in 1..100) {
            listaDinamica.add(ItemDados("Produto de Farmácia nº $i"))
        }

// Passa essa lista gigante para o adapter
        rv.adapter = MeuAdapter(listaDinamica)

        // 3. Configura o Layout (Lista vertical)
        rv.layoutManager = LinearLayoutManager(this)

        // 4. Conecta o Adapter com a lista
        rv.adapter = MeuAdapter(listaDinamica)
    }
}