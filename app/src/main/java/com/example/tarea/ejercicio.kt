// MutableList para almacenar vendedores
val vendedores = mutableListOf<String>()

// MutableList para almacenar ventas
val ventas = mutableListOf<Double>()

// Función sin parámetros
fun mostrarMenu() {
    println("1. Registrar")
    println("2. Venta")
    println("3. Consultar")
    println("4. Datos")
    println("5. Fin")
}

// Función con return Boolean
fun existeVendedor(nombre: String): Boolean {
    return vendedores.contains(nombre)
}

// Función con return
fun calcularPromedio(total: Double, cantidad: Int): Double {
    if (cantidad == 0) return 0.0
    return total / cantidad
}

// Función con parámetro
fun mostrarCategoria(total: Double) {

    var categoria = ""

    if (total >= 15000) categoria = "Excelente"
    else if (total >= 8000) categoria = "Buena"
    else if (total >= 3000) categoria = "Regular"
    else categoria = "Baja"

    println("Categoria: $categoria")

    // Uso de when
    when (categoria) {
        "Excelente" -> println("20%")
        "Buena" -> println("10%")
        "Regular" -> println("Sin bono")
        "Baja" -> println("Capacitacion")
    }
}

// Programa principal
fun main() {

    // Array requerido
    val categorias = arrayOf("Excelente", "Buena", "Regular", "Baja")

    // List requerida
    val bonos = listOf("20%", "10%", "0%", "Capacitacion")

    // Bucle principal
    while (true) {

        // Mostrar menú
        mostrarMenu()

        val opcion = readln().toInt()

        // Opción 1: Registrar vendedor
        if (opcion == 1) {

            println("Nombre")
            val nombre = readln()

            if (nombre.isBlank()) {
                println("Dato incorrecto")
                continue
            }

            if (existeVendedor(nombre)) {
                println("Ya existe")
                continue
            }

            vendedores.add(nombre)
            ventas.add(0.0)

            // Opción 2: Registrar venta
        } else if (opcion == 2) {

            if (vendedores.isEmpty()) {
                println("Sin vendedores")
                continue
            }

            println(vendedores)

            println("Nombre")
            val nombre = readln()

            if (!existeVendedor(nombre)) {
                println("No existe")
                continue
            }

            val pos = vendedores.indexOf(nombre)

            // Validación de venta
            while (true) {

                println("Venta")
                val venta = readln().toDouble()

                if (venta <= 0) {
                    println("Venta invalida")
                    continue
                }

                ventas[pos] += venta
                break
            }

            // Opción 3: Consultar vendedor
        } else if (opcion == 3) {

            println("Nombre")
            val nombre = readln()

            if (!existeVendedor(nombre)) {
                println("No existe")
                continue
            }

            val pos = vendedores.indexOf(nombre)
            val total = ventas[pos]

            println("Nombre: $nombre")
            println("Ventas: 1")
            println("Total: $total")
            println("Promedio: ${calcularPromedio(total, 1)}")

            mostrarCategoria(total)

            // Opción 4: Estadísticas generales
        } else if (opcion == 4) {

            var totalVendido = 0.0
            var mejor = 0
            var peor = 0

            var excelente = 0
            var buena = 0
            var regular = 0
            var baja = 0

            // Recorrido con for
            for (i in ventas.indices) {

                totalVendido += ventas[i]

                if (ventas[i] > ventas[mejor]) mejor = i
                if (ventas[i] < ventas[peor]) peor = i

                if (ventas[i] >= 15000) excelente++
                else if (ventas[i] >= 8000) buena++
                else if (ventas[i] >= 3000) regular++
                else baja++
            }

            println("Vendedores: ${vendedores.size}")
            println("Ventas: ${ventas.size}")
            println("Total: $totalVendido")
            println("Promedio: ${calcularPromedio(totalVendido, ventas.size)}")

            if (vendedores.isNotEmpty()) {
                println("Mayor: ${vendedores[mejor]}")
                println("Total: ${ventas[mejor]}")

                println("Menor: ${vendedores[peor]}")
                println("Total: ${ventas[peor]}")
            }

            println("Excelente: $excelente")
            println("Buena: $buena")
            println("Regular: $regular")
            println("Baja: $baja")

            // Opción 5: Salir
        } else if (opcion == 5) {

            println("Seguro? S/N")

            if (readln() == "N")
                continue

            // Uso de return para terminar el programa
            return
        }
    }
}