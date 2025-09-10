fun main() {

    println("Ingrese el orden de la matriz (P): ")
    val p = readLine()!!.toInt()

    val matriz = Array(p) { IntArray(p) }

    println("Ingrese los elementos de la matriz:")
    for (i in 0 until p) {
        for (j in 0 until p) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    println("\nMatriz ingresada:")
    for (i in 0 until p) {
        for (j in 0 until p) {
            print("${matriz[i][j]} \t")
        }
        println()
    }

    println("\nDiagonal principal:")
    for (i in 0 until p) {
        print("${matriz[i][i]} ")
    }

    println("\nDiagonal secundaria:")
    for (i in 0 until p) {
        print("${matriz[i][p - 1 - i]} ")
    }

    println("\nTriangular superior:")
    for (i in 0 until p) {
        for (j in 0 until p) {
            if (j > i) print("${matriz[i][j]} ")
        }
    }

    println("\nTriangular inferior:")
    for (i in 0 until p) {
        for (j in 0 until p) {
            if (i > j) print("${matriz[i][j]} ")
        }
    }
}