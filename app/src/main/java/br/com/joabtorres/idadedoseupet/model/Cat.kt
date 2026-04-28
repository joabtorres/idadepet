package br.com.joabtorres.idadedoseupet.model

data class Cat(private val age: Int) {
    fun calculateHumanAge(): Int {
        return when {
            age <= 0 -> 0
            age == 1 -> 15
            age == 2 -> 15 + 9
            else -> 15 + 9 + (age - 2) * 4
        }
    }
}