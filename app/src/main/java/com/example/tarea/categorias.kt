package com.example.tarea

/**
 * Project: Tarea
 * From: com.example.tarea
 * Created by: angelgabrielmoraalejandro
 * On: 09/06/26
 * All rights reserved: 2026
 */

fun main(){

    var saludo = " ola-mundo "
    var vacio = " "

    println("Transformación de Texto")
    println("Saludo: ${saludo.uppercase()}")
    println("Saludo: ${saludo.lowercase()}")
    println("Saludo: ${saludo.replace("o","0")}")
    println("Saludo: ${saludo.trim()}")
    println("Saludo: ${saludo.trimStart()}")
    println("Saludo: ${saludo.trimEnd()}")
    println("Saludo: ${saludo.reversed()}")
    println("Saludo: ${saludo.repeat(2)}")
    println("Saludo: ${saludo.padStart(20,'*')}")
    println("Saludo: ${saludo.padEnd(20,'*')}")

    println()

    println("Validar y buscar")
    println("Saludo: ${saludo.contains("ola")}")
    println("Saludo: ${saludo.startsWith(" ola")}")
    println("Saludo: ${saludo.endsWith("ndo ")}")
    println("Saludo: ${saludo.indexOf("a")}")
    println("Saludo: ${saludo.lastIndexOf("o")}")
    println("Saludo: ${vacio.isNullOrEmpty()}")
    println("Saludo: ${vacio.isEmpty()}")
    println("Saludo: ${vacio.isNullOrBlank()}")
    println("Saludo: ${vacio.isBlank()}")
    println("Saludo: ${saludo.isNotEmpty()}")

    println()

    println("Dividir y extraer")
    println("Saludo: ${saludo.split("-")}")
    println("Saludo: ${saludo.substring(0,3)}")
    println("Saludo: ${saludo.take(4)}")
    println("Saludo: ${saludo.drop(2)}")
    println("Saludo: ${saludo.takeLast(4)}")
    println("Saludo: ${saludo.dropLast(2)}")
    println("Saludo: ${saludo.first()}")
    println("Saludo: ${saludo.last()}")
    println("Saludo: ${saludo.slice(0..3)}")
    println("Saludo: ${saludo.chunked(3)}")

}

