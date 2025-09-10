
fun main() {
    val target = (1..10).random()
    val guess = readln().toInt()

    while (guess != target) {
        if (guess < target) {
            println("Мало")
        } else {
            println("Много")
        }
        val newGuess = readln().toInt()
        if (newGuess == target) break
    }
}