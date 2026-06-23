package com.example.tarea

/**
 * Project: Tarea
 * From: com.example.tarea
 * Created by: angelgabrielmoraalejandro
 * On: 23/06/26
 * All rights reserved: 2026
 */

val participante = mutableListOf<String>()
val puntos = mutableListOf<Int>()

fun existeParticipante(nombre: String): Boolean {
    return participante.contains(nombre)
}

fun calCategoria(puntos_total: Int): String {
    return if (puntos_total >= 1000) {
        "Leyenda"
    } else if (puntos_total >= 500) {
        "Experto"
    } else if (puntos_total >= 200) {
        "Competidor"
    } else {
        "Novato"
    }
}

fun mostrarMenu() {
    println("1. Registrar a un participante")
    println("2. Registro de puntos")
    println("3. Consultar a un participante")
    println("4. Mostrar una estadistica")
    println("5. Fin")
}

fun main() {
    println("Ingresa nombre del participante")
    val nombre_participante = readln()

    if (nombre_participante.isBlank()) {
        println("No se puede")
    }
    else if (existeParticipante(nombre_participante)) {
        println("Ya existe")
    }
    else {
        participante.add(nombre_participante)
        puntos.add(0)
        println("Registrado pa")
    }

    println("Nombre de participante:")
    val nombre_PuntosPar = readln()

    if (!existeParticipante(nombre_PuntosPar)) {
        println("No existe pa")
    }
    else {
        println("Ingresa los puntos")
        val asig_puntos = readln().toInt()

        if (asig_puntos <= 0) {
            println("no se puede 0 o menos de eso")
        }
        else {
            val posicion = participante.indexOf(nombre_PuntosPar)
            puntos[posicion] += asig_puntos

            println("puntos agregados")
        }
    }

    println("Nombre del participante:")
    val nombre_consulta = readln()

    if (!existeParticipante(nombre_consulta)) {
        println("No existe pa")
    }
    else {
        val posicion = participante.indexOf(nombre_consulta)

        println(nombre_consulta)
        println(puntos[posicion])
        println(calCategoria(puntos[posicion]))
    }
}