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

        // 2. Cria a lista de dados
        val lista = listOf(
            ItemDados("Vencimento Próximo: Dipirona"),
            ItemDados("Vencimento Próximo: Protetor Solar"),
            ItemDados("Auditoria Setor A"),
            ItemDados("Transferência Loja Centro"),
            ItemDados("Divergência de Estoque: Perfumaria")
        )

        // 3. Configura o Layout (Lista vertical)
        rv.layoutManager = LinearLayoutManager(this)

        // 4. Conecta o Adapter com a lista
        rv.adapter = MeuAdapter(lista)
    }
}