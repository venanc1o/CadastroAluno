package br.unisanta.cadastroaluno.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// Imports corrigidos
import br.unisanta.cadastroaluno.R
import br.unisanta.cadastroaluno.model.Aluno
import br.unisanta.cadastroaluno.view.MatriculaActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtNome = findViewById<EditText>(R.id.edtNome)
        val btnProximo = findViewById<Button>(R.id.btnProximo)

        btnProximo.setOnClickListener {
            val nome = edtNome.text.toString().trim()
            if (nome.isNotEmpty()) {
                val aluno = Aluno(nome)
                val intent = Intent(this, MatriculaActivity::class.java)
                intent.putExtra("ALUNO_OBJETO", aluno)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Por favor, digite o nome do aluno.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}