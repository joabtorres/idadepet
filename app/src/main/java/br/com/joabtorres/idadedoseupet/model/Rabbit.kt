package br.com.joabtorres.idadedoseupet.model

data class Rabbit(private val age: Int) {
    fun calculateHumanAge(): Int {
        return if (age <= 0) {
            0
        } else {
            16 + (age - 1) * 6
        }
    }
}