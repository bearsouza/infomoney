package com.example.infomoney.memory

import com.example.infomoney.model.Despesa
import com.example.infomoney.model.Receita
import com.example.infomoney.model.Sonho

object DadosMemoria {

    val receitas = mutableListOf<Receita>()
    val despesas = mutableListOf<Despesa>()
    var sonho: Sonho? = null

    fun totalReceitas(mes: String): Double {
        return receitas
            .filter { it.mes == mes }
            .sumOf { it.valor }
    }

    fun totalDespesas(mes: String): Double {
        return despesas
            .filter { it.mes == mes }
            .sumOf { it.valor }
    }
}