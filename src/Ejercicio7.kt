fun main() {
    println("Ingrese el número de filas (N): ")
    val n = readLine()!!.toInt()
    println("Ingrese el número de columnas (M): ")
    val m = readLine()!!.toInt()

    val matriz = Array(n) { IntArray(m) }
    println("\nIngrese los elementos de la matriz:")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    println("\nMatriz original:")
    mostrarMatriz(matriz)

// a) Eliminar fila x
            println("\nIngrese el índice de la fila a eliminar (0 a ${n - 1}): ")
    val filaEliminar = readLine()!!.toInt()
    if (filaEliminar in 0 until n) {
        val matrizSinFila = matriz.filterIndexed { index, _ -> index != filaEliminar
        }.toTypedArray()
        println("\nMatriz después de eliminar la fila $filaEliminar:")
        mostrarMatriz(matrizSinFila)
    } else {
        println("Fila inválida")
    }

    // b) Eliminar columna y
    println("\nIngrese el índice de la columna a eliminar (0 a ${m - 1}): ")
    val colEliminar = readLine()!!.toInt()
    if (colEliminar in 0 until m) {
        val matrizSinColumna = Array(n) { i ->
            matriz[i].filterIndexed { index, _ -> index != colEliminar }.toIntArray()
        }
        println("\nMatriz después de eliminar la columna $colEliminar:")
        mostrarMatriz(matrizSinColumna)
    } else {
        println("Columna inválida")
    }
}

// Función auxiliar para mostrar matrices
fun mostrarMatriz(matriz: Array<IntArray>) {
    for (fila in matriz) {
        for (valor in fila) {
            print("$valor\t")
        }
        println()
    }
}