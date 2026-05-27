class Marciano {

    fun responda(frase: String): String {
        val texto = frase.trim()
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

        if (Regex("\\beu\\b", RegexOption.IGNORE_CASE).containsMatchIn(texto)) {
            return "A responsabilidade é sua"
        }

        return "Tudo bem, como quiser"
    }
}

fun main() {

    val robo = Marciano()
    println("Digite uma frase para o Marciano:")
    val entrada = readLine() ?: ""
    val resposta = robo.responda(entrada)
    println("Marciano respondeu: $resposta")
}