package parking

data class Car(val registration: String, val color: String) {
    override fun toString(): String {
        return "$registration $color"
    }
}

class CarBuilder {
    var registration: String = ""
    var color: String = ""

    fun build(): Car {
        return Car(registration, color)
    }
}

fun car(init: CarBuilder.() -> Unit): Car {
    val builder = CarBuilder()
    builder.init()
    return builder.build()
}