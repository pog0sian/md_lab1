
class Vector(private val x: Double, private val y: Double, private val z: Double) {

    fun length(): Double =
        Math.sqrt(x * x + y * y + z * z)

    fun dot(other: Vector): Double =
        x * other.x + y * other.y + z * other.z

    infix fun scalar(other: Vector): Double = this.dot(other)

    operator fun times(other: Vector): Double = this.dot(other)

}

fun dotVector(v1: Vector, v2: Vector): Double = v1.dot(v2)

fun main() {
    val v1 = Vector(1.0, 2.0, 3.0)
    val v2 = Vector(4.0, 5.0, 6.0)

    println("Длина v1: ${v1.length()}")
    println("Длина v2: ${v2.length()}")

    println("Скалярное произведение (dot): ${v1.dot(v2)}")
    println("Скалярное произведение (infix): ${v1 scalar v2}")
    println("Скалярное произведение (operator): ${v1 * v2}")

    println("Скалярное произведение (функция): ${dotVector(v1, v2)}")
}