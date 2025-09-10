
class NumberArray(private val numbers: IntArray) {

    fun sumPositive(): Int =
        numbers.filter { it > 0 }.sum()

    fun product(): Int =
        numbers.fold(1) { acc, n -> acc * n }

    fun average(): Double =
        if (numbers.isNotEmpty()) numbers.average() else 0.0
}

fun main() {
    val arr = NumberArray(intArrayOf(2, -3, 5, 0, 7))
    println("Сумма положительных: ${arr.sumPositive()}")
    println("Произведение: ${arr.product()}")
    println("Среднее арифметическое: ${arr.average()}")
}