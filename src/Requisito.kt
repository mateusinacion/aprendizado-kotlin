package src

data class Requisito(
    val mensagemErro: String,
    val validacao: (String) -> Boolean
)
