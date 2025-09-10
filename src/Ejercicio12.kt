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
            matriz[i][j] = when {
                i == 0 || i == n - 1 || j == 0 || j == n - 1 -> 4  // Bordes
                i == j || i + j == n - 1 -> 4                  // Diagonales
                else -> 1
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