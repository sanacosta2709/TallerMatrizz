fun main() {
    println("Ingrese el valor de N (impar y mayor que 3):")
    val n = readLine()!!.toInt()

    if (n <= 3 || n % 2 == 0) {
        println("Error: N debe ser impar y mayor que 3")
        return
    }

    val matriz = Array(n) { IntArray(n) }

    for (i in 0 until n) {
        for (j in 0 until n) {
            matriz[i][j] = if (i == 0 || i == n - 1 || j == 0 || j == n - 1) {
                1  // Bordes
            } else {
                0  // Interior
            }
        }
    }

    println("Matriz generada:")
    for (i in 0 until n) {
        for (j in 0 until n) {
            print("${matriz[i][j]} ")
        }
        println()
    }
}