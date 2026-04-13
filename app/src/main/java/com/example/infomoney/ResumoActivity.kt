package com.example.infomoney

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.infomoney.memory.DadosMemoria

class ResumoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resumo)

        val txtResumo = findViewById<TextView>(R.id.txtResumo)
        val mesSelecionado = "04/2026"

        val totalReceitas = DadosMemoria.totalReceitas(mesSelecionado)
        val totalDespesas = DadosMemoria.totalDespesas(mesSelecionado)
        val saldo = totalReceitas - totalDespesas

        val sonho = DadosMemoria.sonho
        val falta = sonho?.valor?.minus(saldo) ?: 0.0

        txtResumo.text = """
            Mês: $mesSelecionado
            
            Total de Receitas: R$ $totalReceitas
            Total de Despesas: R$ $totalDespesas
            Saldo: R$ $saldo
            
            Sonho: ${sonho?.nome ?: "Não definido"}
            Falta para alcançar: R$ $falta
        """.trimIndent()
    }
}