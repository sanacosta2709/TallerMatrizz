fun main() {
    println("Ingrese el número de filas (M): ")
    val m = readLine()!!.toInt()

    println("Ingrese el número de columnas (N): ")
    val n = readLine()!!.toInt()

    val matriz = Array(m) { IntArray(n) }

    println("Ingrese los elementos de la matriz:")
    for (i in 0 until m) {
        for (j in 0 until n) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    println("Ingrese el número K para multiplicar la matriz:")
    val k = readLine()!!.toInt()

    val matrizResultado = Array(m) { IntArray(n) }

    for (i in 0 until m) {
        for (j in 0 until n) {
            matrizResultado[i][j] = matriz[i][j] * k
        }
    }

    println("\nMatriz resultante (multiplicada por $k):")
    for (i in 0 until m) {
        for (j in 0 until n) {
            print("${matrizResultado[i][j]} \t")
        }
        println()
    }
}