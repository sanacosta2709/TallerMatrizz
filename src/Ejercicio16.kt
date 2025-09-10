fun main() {
    println("Ingrese el valor de N (impar y mayor que 3):")
    val n = readLine()!!.toInt()

    if (n <= 3 || n % 2 == 0) {
        println("Error: N debe ser impar y mayor que 3")
        return
    }

    val matriz = Array(n) { IntArray(n) }
    var valor = 1

    for (i in 0 until n) {
        matriz[i][i] = valor++
    }

    for (j in 1 until n) {   // columnas
        var fila = j - 1
        var col = j
        while (fila >= 0) {
            matriz[fila][col] = valor++
            fila--
            col++
            if (col >= n) break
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