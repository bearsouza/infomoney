package com.example.infomoney

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.infomoney.memory.DadosMemoria
import com.example.infomoney.model.Despesa

class DespesaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_despesa)

        val edtMes = findViewById<EditText>(R.id.edtMes)
        val edtValor = findViewById<EditText>(R.id.edtValor)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)

        btnSalvar.setOnClickListener {
            val mes = edtMes.text.toString()
            val valor = edtValor.text.toString().toDouble()

            DadosMemoria.despesas.add(Despesa(mes, valor))

            Toast.makeText(this, "Despesa adicionada!", Toast.LENGTH_SHORT).show()
        }
    }
}