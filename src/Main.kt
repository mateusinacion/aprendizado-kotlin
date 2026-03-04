package src

fun main() {
    // Lista de regras de validação de senha
    val listaDeRegras = listOf(
        Requisito("❌ Mínimo de 5 caracteres") { senha ->
            senha.length >= 5
        },
        Requisito("❌ Deve conter pelo menos uma LETRA MAIÚSCULA") { senha ->
            senha.any { it.isUpperCase() }
        },
        Requisito("❌ Deve conter pelo menos um NÚMERO") { senha ->
            senha.any { it.isDigit() }
        },
        Requisito("❌ Deve conter a palavra 'kotlin' (sem distinguir maiúsculas/minúsculas)") { senha ->
            senha.lowercase().contains("kotlin")
        },
        Requisito("❌ Deve conter o ano 2026") { senha ->
            senha.contains("2026")
        },
        Requisito("❌ Deve conter pelo menos um emoji (ex: ❄, ✨, 🔥)") { senha ->
            senha.any { it.code > 127 && !it.isLetter() && !it.isDigit() }
        },
        Requisito("❌ A senha deve conter a maior palavra da língua portuguesa.") { senha ->
            senha.contains("Pneumoultramicroscopicossilicovulcanoconiótico", true)
        },
        Requisito("❌ Deve possuir menos de 60 caracteres" ) { senha ->
            senha.length < 60
        }
    )


    var senhaValida = false
    while (!senhaValida) {
        print("Digite sua senha super forte: ")
        val senha = readLine() ?: ""

        var todasAsRegrasPassaram = true
        for (regra in listaDeRegras) {
            if (!regra.validacao(senha)) {
                println("⚠️  ${regra.mensagemErro}")
                todasAsRegrasPassaram = false
                break
            }
        }


        if (todasAsRegrasPassaram) {
            println("Senha criada com sucesso: $senha")
            senhaValida = true
        }
    }
}