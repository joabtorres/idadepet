package br.com.joabtorres.idadedoseupet.model

data class Dog(private val age: Int) {
    fun calculateHumanAge(): Int {
        return if (age <= 2) {
            (age * 10.5).toInt()
        } else {
            val primeirosAnos = 2 * 10.5
            val anosExtras = (age - 2) * 4
            (primeirosAnos + anosExtras).toInt()
        }
    }
}