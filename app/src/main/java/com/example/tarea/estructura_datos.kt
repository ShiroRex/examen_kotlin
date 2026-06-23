package com.example.tarea

/**
 * Project: Tarea
 * From: com.example.tarea
 * Created by: angelgabrielmoraalejandro
 * On: 16/06/26
 * All rights reserved: 2026
 */

fun main(){
    println("Estructura de datos")


    println("Arreglos con size")
    val pokemon = Array(3){""}
    pokemon[0] = "pikachu"
    pokemon[1] = "charmander"
    pokemon[2] = "Mew"

    println(pokemon[0])
    println(pokemon[1])
    println(pokemon[2])


    println("\nArreglos arrayof")
    val flores = arrayOf("Rosa", "Tulipan", "Lirio")

    println(flores[0])
    println(flores[1])
    println(flores[2])


    println("\nArreglos Bidimencional")
    val tablero = Array(3){ Array(2){0}}

    tablero[0][0] = 10
    tablero[0][1] = 20
    tablero[1][0] = 30
    tablero[1][1] = 40

    for(x in 0..1){
        for(y in 0..1){
            println("${tablero[x][y]}")
        }
    }


    println("\nListas Inmutables y mutables")

//    val lista: List <String>
//    lista = listOf("Pikachu", "Charmander")

    println("\nListas Inmutables")

    val pokemones = listOf("Pikachu", "Charmander")
    println("Lista de pokemon: $pokemones")

    println("\nListas mutables")
    val digimones = mutableListOf("Patamon", "Agumon", "Graymon")
    println("lista de digimones: $digimones")

    digimones.add("Floramon")
    println("lista de digimones: $digimones")

    digimones.remove("Patamon")
    println("lista de digimones: $digimones")

    digimones.removeAt(0)
    println("lista de digimones: $digimones")

    digimones[0] = "MetalSkullGraymon"
    println("lista de digimones: $digimones")


}
