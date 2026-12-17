
fun isPrime(x: Int): Boolean {
    if (x < 2) return false
    if (x == 2) return true
    if (x % 2 == 0) return false
    var d = 3
    while (d * d <= x) {
        if (x % d == 0) return false
        d += 2
    }
    return true
}

fun printTwinPrimes(n: Int) {
    val left = n
    val right = 2 * n
    println("Пары «близнецов» из отрезка [$left, $right]:")

    var found = false
    for (i in left..right - 2) {
        if (isPrime(i) && isPrime(i + 2)) {
            println("($i, ${i + 2})")
            found = true
        }
    }
    if (!found) println("Таких пар нет.")
}

fun main() {
    print("Введите натуральное число n > 2: ")
    val n = readLine()?.toIntOrNull()

    if (n == null || n <= 2) {
        println("Ошибка: n должно быть натуральным числом больше 2.")
        return
    }

    printTwinPrimes(n)
}