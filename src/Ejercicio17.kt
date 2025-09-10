fun main() {
    println("Ingrese el valor de N (impar y mayor que 3):")
    val n = readLine()!!.toInt()

    if (n <= 3 || n % 2 == 0) {
        println("Error: N debe ser impar y mayor que 3")
        return
    }

    val matriz = Array(n) { IntArray(n) { 0 } }

    for (j in 0 until n) {
        matriz[0][j] = 1
        matriz[n-1][j] = 1
    }

    for (i in 0 until n) {
        matriz[i][n-1-i] = 1
    }

    println("Matriz generada:")
    for (i in 0 until n) {
        for (j in 0 until n) {
            print("${matriz[i][j]} ")
        }
        println()
    }
}