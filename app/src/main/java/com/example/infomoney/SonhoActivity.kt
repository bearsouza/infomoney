package com.example.infomoney

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.infomoney.memory.DadosMemoria
import com.example.infomoney.model.Sonho

class SonhoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sonho)

        val edtNome = findViewById<EditText>(R.id.edtNome)
        val edtValor = findViewById<EditText>(R.id.edtValor)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)

        btnSalvar.setOnClickListener {
            val nome = edtNome.text.toString()
            val valor = edtValor.text.toString().toDouble()

            DadosMemoria.sonho = Sonho(nome, valor)

            Toast.makeText(this, "Sonho salvo!", Toast.LENGTH_SHORT).show()
        }
    }
}