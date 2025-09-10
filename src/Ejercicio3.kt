fun main() {
    println("Ingrese el número de filas (A): ")
    val a = readLine()!!.toInt()

    println("Ingrese el número de columnas (B): ")
    val b = readLine()!!.toInt()

    val matriz = Array(a) { IntArray(b) }

    println("Ingrese los elementos de la matriz:")
    for (i in 0 until a) {
        for (j in 0 until b) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    val transpuesta = Array(b) { IntArray(a) }

    for (i in 0 until a) {
        for (j in 0 until b) {
            transpuesta[j][i] = matriz[i][j]
        }
    }

    println("\nMatriz original:")
    for (i in 0 until a) {
        for (j in 0 until b) {
            print("${matriz[i][j]} \t")
        }
        println()
    }

    println("\nMatriz transpuesta:")
    for (i in 0 until b) {
        for (j in 0 until a) {
            print("${transpuesta[i][j]} \t")
        }
        println()
    }
}