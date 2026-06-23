package com.example.tarea

/**
 * Project: Tarea
 * From: com.example.tarea
 * Created by: angelgabrielmoraalejandro
 * On: 09/06/26
 * All rights reserved: 2026
 */

fun main(){
    println("Bucle For")

    println("For con rango")
    for(i in 1..5){
        println(i)
    }

    println("For con rango dinamico")
    var flor = "Lirio"

    for(i in 0 until flor.length){
        println("La letra en $i : ${flor[i]}")
    }

    for(i in flor){
        println(i)
    }

    println("ForEach")

    flor.forEach {
        println(it)
    }
}