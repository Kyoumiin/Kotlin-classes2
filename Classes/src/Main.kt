import model.Funcionario
import model.Pessoa
import java.time.LocalDate

fun main(args: Array<String>) {

    var pessoa = Pessoa()
    pessoa.nome = "maria"
    pessoa.peso = 58
    pessoa.exibirDados()

    var funcionario = Funcionario()
    funcionario.nome = "josé"
    funcionario.peso = 78
    funcionario.altura = 1.85
    funcionario.cargo = "Desenvolvedor"
    funcionario.salario = 15000.0

    funcionario.exibirDados()


    }

