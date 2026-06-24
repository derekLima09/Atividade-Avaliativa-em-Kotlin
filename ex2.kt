package org.example

fun main(args: Array<String>) {

    var lado1 = 2
    var lado2 = 2
    var lado3 = 2

    if (lado1 < lado2 + lado3 && lado2 < lado3 + lado1 && lado3 < lado2 + lado1) {

        if (lado1 == lado2 && lado2 == lado3) {
            println("Triangulo equilatero")
        } else if (lado1 == lado2 || lado2 == lado3 || lado1 == lado3) {
            println("Triangulo isosceles")
        } else {
            println("Triangulo escaleno")
        }
    } else {
        println("O triangulo inserido é invalido")
    }
}