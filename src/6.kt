
fun main() {
    val a = readln().toDouble()
    val b = readln().toDouble()
    val c = readln().toDouble()
    quadraticRoot(a, b, c)

}


fun sqr(n : Double): Double {
    return n * n
}

fun discriminant(a : Double, b : Double, c : Double): Double {
    return sqr(b) - 4 * a * c
}

fun rootsNumber(a : Double, b : Double, c : Double): Int {
    val d = discriminant(a, b, c)
    return when {
        d > 0 -> 2
        d == 0.0 -> 1
        else -> 0
    }
}

fun quadraticRoot(a: Double, b: Double, c: Double): Unit {
    val d = discriminant(a, b, c)
    val roots = rootsNumber(a, b, c)
    when (roots) {
        0 -> println("Нет действительных корней")
        1 -> println("Один корень: ${-b / (2 * a)}")
        2 -> {
            val x1 = (-b + Math.sqrt(d)) / (2 * a)
            val x2 = (-b - Math.sqrt(d)) / (2 * a)
            println("Два корня: $x1 и $x2")
        }
    }
}

