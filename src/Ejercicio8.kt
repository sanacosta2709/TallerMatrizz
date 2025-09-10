fun main() {
    println("Ingrese el tamaño de la matriz (N x N): ")
    val n = readLine()!!.toInt()

    val matriz = Array(n) { IntArray(n) }

    println("\nIngrese los elementos de la matriz:")
    for (i in 0 until n) {

                for (j in 0 until n) {
                    print("Elemento [$i][$j]: ")
                    matriz[i][j] = readLine()!!.toInt()
                }
    }

    println("\nMatriz original:")
    mostrarMatriz(matriz)

    for (i in 0 until n) {
        for (j in 0 until n) {
            matriz[i][j] = if (matriz[i][j] < 0) 0 else 9
        }
    }

    println("\nMatriz después de reemplazar:")
    mostrarMatriz(matriz)
}

fun mostrarMatriz(matriz: Array<IntArray>) {
    for (fila in matriz) {
        for (valor in fila) {
            print("$valor\t")
        }
        println()
    }
}