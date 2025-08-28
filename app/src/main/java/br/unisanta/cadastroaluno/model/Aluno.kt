package br.unisanta.cadastroaluno.model

import java.io.Serializable

data class Aluno(
    val nome: String,
    var matricula: String = ""
) : Serializable