class Marciano {
    fun responda(
        frase: String,
        valor1: Double? = null,
        valor2: Double? = null
    ): String {

        val texto = frase.trim()
        if (texto.equals("some", ignoreCase = true)) {
            if (valor1 != null && valor2 != null) {
                val resultado = valor1 + valor2
                return "Essa eu sei: $resultado"
            }
        }

        if (texto.equals("subtraia", ignoreCase = true)) {
            if (valor1 != null && valor2 != null) {
                val resultado = valor1 - valor2
                return "Essa eu sei: $resultado"
            }
        }

        if (texto.equals("multiplique", ignoreCase = true)) {
            if (valor1 != null && valor2 != null) {
                val resultado = valor1 * valor2
                return "Essa eu sei: $resultado"
            }
        }

        if (texto.equals("divida", ignoreCase = true)) {
            if (valor1 != null && valor2 != null) {
                if (valor2 == 0.0) {
                    return "Não é possível dividir por zero"
                }
                val resultado = valor1 / valor2
                return "Essa eu sei: $resultado"
            }
        }

        if (texto.isEmpty()) {
            return "Não me incomode"
        }

        val ehPergunta = texto.endsWith("?")
        val ehGrito = texto.any { it.isLetter() } && texto == texto.uppercase()

        if (ehPergunta && ehGrito) {
            return "Relaxa, eu sei o que estou fazendo!"
        }

        if (ehGrito) {
            return "Opa! Calma aí!"
        }

        if (ehPergunta) {
            return "Certamente"
        }

        if (
            Regex("\\beu\\b", RegexOption.IGNORE_CASE)
                .containsMatchIn(texto)
        ) {
            return "A responsabilidade é sua"
        }

        return "Tudo bem, como quiser"
    }
}

fun main() {
    val robo = Marciano()
    println("Digite uma frase ou operação:")
    val comando = readln()
    if (
        comando.equals("some", true) ||
        comando.equals("subtraia", true) ||
        comando.equals("multiplique", true) ||
        comando.equals("divida", true)
    ) {
        println("Digite o primeiro valor:")
        val valor1 = readln().toDouble()
        println("Digite o segundo valor:")
        val valor2 = readln().toDouble()
        val resposta = robo.responda(comando, valor1, valor2)
        println("Marciano respondeu: $resposta")
    } else {
        val resposta = robo.responda(comando)
        println("Marciano respondeu: $resposta")
    }
}