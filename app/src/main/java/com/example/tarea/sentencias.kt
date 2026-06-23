package com.example.tarea

/**
 * Project: Tarea
 * From: com.example.tarea
 * Created by: angelgabrielmoraalejandro
 * On: 09/06/26
 * All rights reserved: 2026
 */

fun main() {
    println("condicionales")

    var a = 10
    var b = 20
    var c = a + b

    if (c >= 60) {
        println("Si es mayor o igual a 60")
    } else if (c <= 50) {
        println("Si es menor o igual a 50")
    } else {
        println("No es ninguna de las anteriores")
    }

    println("Ingresa el número de tarjeta")
    var tarjeta = readln()


    when (tarjeta) {
        "101" -> println("100.00 MXN")
        "102" -> println("200.00 MXN")
        "103" -> println("300.00 MXN")
        "104" -> println("400.00 MXN")
        "105" -> {
            println("10000.00")
            println("20000.00")
        }
        "106" -> println("600.00 MXN")
        else -> println("Tarjeta no encontrada")
    }
}