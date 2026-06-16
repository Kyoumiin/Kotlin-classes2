package model

class Funcionario: Pessoa() {

    var cargo: String = ""
    var salario: Double = 0.0

    override fun exibirDados(){
        println("nome: $nome")
        println("peso: $peso")
        println("altura: $altura")
        println("data nasc: $dataNascimento")
        println("idade: $idade")
        println("salario: $salario")
        println("cargo: $cargo")
        println("-------------------------------")
    }





}