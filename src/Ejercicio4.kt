fun main() {
    var n: Int
    var m: Int

    do {
        println("Ingrese el número de filas (N): ")
        n = readLine()!!.toInt()
        println("Ingrese el número de columnas (M): ")
        m = readLine()!!.toInt()

        if (n <= 0 || m <= 0) {
            println("N y M deben ser números positivos. Intente de nuevo.")
        }
    } while (n <= 0 || m <= 0)

    val matriz = Array(n) { IntArray(m) }

    println("\nIngrese los elementos de la matriz:")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    // a) Señalo si es cuadrada
    if (n == m) {
        println("\nLa matriz ES cuadrada")
    } else {
        println("\nLa matriz NO es cuadrada")
    }

    // b) Promedio de los elementos
    var sumaTotal = 0
    for (i in 0 until n) {
        for (j in 0 until m) {
                    sumaTotal += matriz[i][j]
        }
    }
    val promedioTotal = sumaTotal.toDouble() / (n * m)
    println("\nPromedio de todos los elementos: $promedioTotal")

    // c) Promedio por fila
    println("\nPromedio por fila:")
    for (i in 0 until n) {
        var sumaFila = 0
        for (j in 0 until m) {
            sumaFila += matriz[i][j]
        }
        val promedioFila = sumaFila.toDouble() / m
        println("Fila $i → $promedioFila")
    }

    // d) Promedio por columna
    println("\nPromedio por columna:")
    for (j in 0 until m) {
        var sumaColumna = 0
        for (i in 0 until n) {
            sumaColumna += matriz[i][j]
        }
        val promedioColumna = sumaColumna.toDouble() / n
        println("Columna $j → $promedioColumna")
    }
}
