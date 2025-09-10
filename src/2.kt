
fun main() {
    var count = 0
    var sum = 0
    while (true) {
        val input = readln().toInt()
        if (input == 0) break
        count++
        sum += input
    }

    val average = if (count > 0) sum.toDouble() / count else 0.0
    println("Количество чисел: $count")
    println("Сумма: $sum")
    println("Среднее: $average")
}