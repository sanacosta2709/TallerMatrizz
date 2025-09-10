fun main() {
    println("Ingrese el valor de N (impar y mayor que 3):")
    val n = readLine()!!.toInt()

    if (n <= 3 || n % 2 == 0) {
        println("Error: N debe ser impar y mayor que 3")
        return
    }

    val matriz = Array(n) { IntArray(n) }
    var num = 1

    var top = 0
    var bottom = n - 1
    var left = 0
    var right = n - 1

    while (num <= n * n) {
        // Izquierda → Derecha
        for (j in left..right) {
            matriz[top][j] = num++
        }
        top++

        for (i in top..bottom) {
            matriz[i][right] = num++
        }
        right--

        if (top <= bottom) {
                    for (j in right downTo left) {
                        matriz[bottom][j] = num++
                    }
            bottom--
        }
        if (left <= right) {
            for (i in bottom downTo top) {
                matriz[i][left] = num++
            }
            left++
        }
    }
    println("Matriz generada:")
    for (i in 0 until n) {
        for (j in 0 until n) {
            print("${matriz[i][j]} ".padStart(3))
        }
        println()
    }
}