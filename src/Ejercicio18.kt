fun main() {
    println("Ingrese el valor de N (impar y mayor que 3):")
    val n = readLine()!!.toInt()

    if (n <= 3 || n % 2 == 0) {
        println("Error: N debe ser impar y mayor que 3")
        return
    }

    val matriz = Array(n) { IntArray(n) { 0 } }
    var num = 1

    for (diag in 0 until n) {
        var i = n - 1
        var j = diag
        while (i >= 0 && j >= 0) {
            matriz[i][j] = num++
            i--
            j--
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