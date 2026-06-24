package org.example

import kotlin.math.sqrt

fun main(args: Array<String>) {

    var coef1 = 2.0
    var coef2 = -2.0
    var coef3 = -2.0

    var delta : Double = (coef2*coef2) - 4*coef1*coef3
    if (delta < 0.0) {
        var hipo1 : Double = (-coef2 + sqrt(delta)) / (2*coef1)
        var hipo2 : Double = (-coef2 - sqrt(delta)) / (2*coef1)
        println("x1 = $hipo1 \nx2 = $hipo2")
    }
    else if (delta > 0.0) {
        var hipo1 : Double = (-coef2 + sqrt(delta)) / (2*coef1)
        println("x1 = $hipo1")
    }
    else {
        println("Nao ha raizes reais")
    }

}