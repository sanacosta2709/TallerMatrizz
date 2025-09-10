fun main() {
    println("Ingrese el número de filas (N): ")
    val n = readLine()!!.toInt()
    println("Ingrese el número de columnas (M): ")
    val m = readLine()!!.toInt()

    val matrizA = Array(n) { IntArray(m) }
    println("\nIngrese los elementos de la primera matriz (A):")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("A[$i][$j]: ")
            matrizA[i][j] = readLine()!!.toInt()
        }
    }

    val matrizB = Array(n) { IntArray(m) }
    println("\nIngrese los elementos de la segunda matriz (B):")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("B[$i][$j]: ")
            matrizB[i][j] = readLine()!!.toInt()
        }
    }

    // a) Suma de matrices
    val suma = Array(n) { IntArray(m) }
    for (i in 0 until n) {
        for (j in 0 until m) {
            suma[i][j] = matrizA[i][j] + matrizB[i][j]
        }
    }

    println("\nMatriz resultante de la suma (A + B):")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("${suma[i][j]} \t")
        }
        println()
    }

    // b) Multiplicación de matrices
    // Para multiplicar A (n x m) con B (n x m), debemos tener m = n
    if (m == n) {

        val multiplicacion = Array(n) { IntArray(m) }
        for (i in 0 until n) {
            for (j in 0 until m) {
                var sumaProducto = 0
                for (k in 0 until m) {
                    sumaProducto += matrizA[i][k] * matrizB[k][j]
                }
                multiplicacion[i][j] = sumaProducto
            }
        }

        println("\nMatriz resultante de la multiplicación (A x B):")
        for (i in 0 until n) {
            for (j in 0 until m) {
                print("${multiplicacion[i][j]} \t")
            }
            println()
        }
    } else {

    }
}