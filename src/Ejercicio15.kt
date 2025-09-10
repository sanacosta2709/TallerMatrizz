fun main() {
    println("Ingrese el valor de N (impar y mayor que 3):")
    val n = readLine()!!.toInt()

    if (n <= 3 || n % 2 == 0) {
        println("Error: N debe ser impar y mayor que 3")
        return
    }

    val matriz = Array(n) { IntArray(n) }
    var valor = 1

    for (col in 0 until n) {
        var i = 0

        var j = col
        while (i < n && j >= 0) {
            matriz[i][j] = valor++
            i++
            j--
        }
    }

    for (fila in 1 until n) {
        var i = fila
        var j = n - 1
        while (i < n && j >= 0) {
            matriz[i][j] = valor++
            i++
            j--
        }
    }

    println("Matriz generada:")
    for (i in 0 until n) {
        for (j in 0 until n) {
            print("${matriz[i][j]} ".padStart(4))
        }
        println()
    }
}