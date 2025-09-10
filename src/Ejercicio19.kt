fun main() {
    println("Ingrese el valor de N (impar y mayor que 3):")
    val n = readLine()!!.toInt()

    if (n <= 3 || n % 2 == 0) {
        println("Error: N debe ser impar y mayor que 3")
        return
    }

    val matriz = Array(n) { IntArray(n) { 0 } }
    var num = 1

    val dx = arrayOf(0, -1, 0, 1)
    val dy = arrayOf(1, 0, -1, 0)

    var x = n / 2
    var y = n / 2
    matriz[x][y] = num++

    var pasos = 1
    var dir = 0

    while (num <= n * n) {
        for (i in 0 until 2) { // cada 2 direcciones se aumenta pasos
            for (j in 0 until pasos) {
                if (num > n * n) break
                x += dx[dir]
                y
