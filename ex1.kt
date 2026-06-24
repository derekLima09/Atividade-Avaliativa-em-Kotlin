package org.example

fun main(args: Array<String>) {

    val num1 = 1
    val num2 = 2
    val num3 = 100
    val num4 = 4
    val num5 = 5

    if (num1 > num2 && num1 > num3 && num1 > num4 && num1 > num5) {
        println("Maior: $num1")
    }
    else if (num2 > num1 && num2 > num3 && num2 > num4 && num2 > num5) {
        println("Maior: $num2")
    }
    else if (num3 > num1 && num3 > num2 && num3 > num4 && num3 > num5) {
        println("Maior: $num3")
    }
    else if (num4 > num1 && num4 > num2 && num4 > num3 && num4 > num5) {
        println("Maior: $num4")
    }
    else if (num5 > num1 && num5 > num2 && num5 > num3 && num5 > num4) {
        println("Maior: $num5")
    }

    if (num1 < num2 && num1 < num3 && num1 < num4 && num1 < num5) {
        println("Menor: $num1")
    }
    else if (num2 < num1 && num2 < num3 && num2 < num4 && num2 < num5) {
        println("Menor: $num2")
    }
    else if (num3 < num1 && num3 < num2 && num3 < num4 && num3 < num5) {
        println("Menor: $num3")
    }
    else if (num4 < num1 && num4 < num2 && num4 < num3 && num4 < num5) {
        println("Menor: $num4")
    }
    else if (num5 < num1 && num5 < num2 && num5 < num3 && num5 < num4) {
        println("Menor: $num5")
    }

}