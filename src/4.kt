import kotlin.math.sqrt

fun main() {
    val n = readln().toInt()
    var count = 0
    var num = 2

    while (count < n) {
        var isPrime = true
        for (i in 2..sqrt(num.toDouble()).toInt()) {
            if (num % i == 0) {
                isPrime = false
                break
            }
        }
        if (isPrime) {
            println(num)
            count++
        }
        num++
    }
}