package model

import java.time.LocalDate
import java.time.Period

open class Pessoa {

    // Propriedades/campo/atributo do objeto
    var nome: String = ""
    var dataNascimento: LocalDate = LocalDate.of(2000, 5, 10)
    var peso: Int = 0
    var altura: Double = 0.0

    val idade: Int
    get(){
        return Period.between(dataNascimento, LocalDate.now()).years
    }

    // métodos / comportamento
   open fun exibirDados() {
        println("nome: $nome")
        println("peso: $peso")
        println("altura: $altura")
        println("data nasc: $dataNascimento")
        println("idade: $idade")
        println("-------------------------------")
    }
//    fun calcularIdade(): Int {
//        var idade = Period.between(dataNascimento, LocalDate.now()).years
//        return idade
//
//        }


    }

