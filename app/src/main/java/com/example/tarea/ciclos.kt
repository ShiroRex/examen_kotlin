package com.example.tarea

/**
 * Project: Tarea
 * From: com.example.tarea
 * Created by: angelgabrielmoraalejandro
 * On: 12/06/26
 * All rights reserved: 2026
 */

fun main (){
    println("Ciclos While y Do while")

    var contador = 1

    println("Ciclos while")

    while (contador <= 5){
        println("El valor del contador es: $contador")
        contador ++
    }


    println("Ciclos do while")
    do {
        contador--
        println("El valor del contador en do-while es: $contador")

    } while (contador > 1)
}