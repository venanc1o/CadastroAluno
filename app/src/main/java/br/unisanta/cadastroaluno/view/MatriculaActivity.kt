package br.unisanta.cadastroaluno.view

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.*
import br.unisanta.cadastroaluno.R
import br.unisanta.cadastroaluno.model.Aluno

class MatriculaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_aluno)

        val txtNomeAluno = findViewById<TextView>(R.id.txtNomeAluno)
        val txtMatricula = findViewById<TextView>(R.id.txtMatricula)
        val btnGerarMatricula = findViewById<Button>(R.id.btnGerarMatricula)

        val intent = intent
        val aluno = intent.getSerializableExtra("ALUNO_OBJETO") as? Aluno

        if (aluno != null) {
            // Exibe o nome do aluno que foi passado da tela anterior
            txtNomeAluno.text = "Nome: ${aluno.nome}"

            btnGerarMatricula.setOnClickListener {
                // Gera um número de matrícula aleatório (ex: 5 dígitos)
                val numeroAleatorio = Random().nextInt(90000) + 10000
                aluno.matricula = numeroAleatorio.toString()

                // Exibe o nome e a matrícula na tela
                txtMatricula.text = "Matrícula: ${aluno.matricula}"
            }
        } else {
            // Caso não receba o objeto, exibe uma mensagem de erro
            txtNomeAluno.text = "Erro: Dados do aluno não encontrados."
        }
    }
}