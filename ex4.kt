package org.example

fun main(args: Array<String>){

    val sx = "Masculino"
    val alt = 1.70

    if(sx == "Feminino") {
        val peso = (62.1 * alt) - 47
        println("Peso ideal: $peso")
    } else if (sx == "Masculino") {
        val peso = (67.7 * alt) - 58
        println("Peso ideal: $peso")
    }
}