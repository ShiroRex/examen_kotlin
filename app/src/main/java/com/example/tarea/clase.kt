package com.example.tarea

/**
 * Project: Variables92
 * From: com.opset.variables92
 * Created by: Angel Mora
 * On: 08/06/26
 * All rights reserved: 2026
 */

fun main(){

    var saludo = " hola-mundo "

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

    var vacio = " "

    println("Validación y Búsqueda")
    println("Saludo: ${saludo.contains("hola")}")
    println("Saludo: ${saludo.startsWith(" hol")}")
    println("Saludo: ${saludo.endsWith("ndo ")}")
    println("Saludo: ${vacio.isNullOrEmpty()}")
    println("Saludo: ${vacio.isEmpty()}")
    println("Saludo: ${vacio.isNullOrBlank()}")
    println("Saludo: ${vacio.isBlank()}")
    println("Saludo: ${saludo.indexOf("o")}")
    println("Saludo: ${saludo.lastIndexOf("o")}")
    println("Saludo: ${saludo.isNotEmpty()}")

    println()

    println("División y Extracción")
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

