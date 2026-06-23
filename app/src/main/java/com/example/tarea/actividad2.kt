package com.example.tarea

/**
 * Project: Tarea
 * From: com.example.tarea
 * Created by: angelgabrielmoraalejandro
 * On: 16/06/26
 * All rights reserved: 2026
 */

fun main() {

    var total = 0
    var menores = 0
    var adultos = 0
    var mayores = 0
    var general = 0
    var vip = 0
    var patrocinador = 0
    var nombreMayor = ""
    var edadMayor = 0

    while (true) {

        println("1- Registrar")
        println("2- Estadisticas")
        println("3- Salir")

        val opcion = readln().toInt()

        if (opcion == 1) {

            while (true) {

                println("Nombre:")
                val nombre = readln()

                if (nombre.isBlank()) {
                    println("Nombre no valido.")
                    continue
                }

                var edad: Int

                do {
                    println("Edad:")
                    edad = readln().toInt()

                    if (edad < 0)
                        println("Edad no valida.")

                } while (edad < 0)

                var boleto: String

                do {
                    println("Boleto:")
                    boleto = readln()

                    if (boleto != "A" && boleto != "B" && boleto != "C")
                        println("Tipo de boleto no valido.")

                } while (boleto != "A" && boleto != "B" && boleto != "C")

                if (edad < 18) menores++
                else if (edad < 60) adultos++
                else mayores++

                when (boleto) {
                    "A" -> { general++; println("General") }
                    "B" -> { vip++; println("VIP") }
                    "C" -> { patrocinador++; println("Total") }
                }

                total++

                if (edad > edadMayor) {
                    edadMayor = edad
                    nombreMayor = nombre
                }

                println("Otro? S/N")

                if (readln() == "N")
                    break
            }

        } else if (opcion == 2) {

            println("Total: $total")
            println("Menores: $menores")
            println("Adultos: $adultos")
            println("Mayores: $mayores")
            println("General: $general")
            println("VIP: $vip")
            println("Patrocinador: $patrocinador")
            println("Mayor edad: $nombreMayor")
            println("Edad: $edadMayor")

        } else if (opcion == 3) {

            if (total == 0) {
                println("No hay registros.")
                return
            }

            println("Evento terminado.")
            return
        }
    }
}