
open class Vehicle(
    open var speed: Int = 0,
    open var name: String = "Транспортное средство"
) {
    open fun start() {
        println("$name начал движение со скоростью $speed км/ч")
    }

    open fun stop() {
        println("$name остановился")
    }
}

class Boat(
    override var speed: Int = 30,
    override var name: String = "Лодка"
) : Vehicle(speed, name) {
    override fun start() {
        println("$name поплыла со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановилась")
    }
}

class Airplane(
    override var speed: Int = 800,
    override var name: String = "Самолет"
) : Vehicle(speed, name) {
    override fun start() {
        println("$name взлетел со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name приземлился")
    }
}

class Tank(
    override var speed: Int = 60,
    override var name: String = "Танк"
) : Vehicle(speed, name) {
    override fun start() {
        println("$name начал движение со скоростью $speed км/ч")
    }

    override fun stop() {
        println("$name остановился")
    }
}