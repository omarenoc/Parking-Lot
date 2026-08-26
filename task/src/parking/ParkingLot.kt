package parking

class ParkingLot {
    private var parkingSpaces: Array<Car?>? = null

    fun performAction(input: List<String>): Boolean {
        try {
            when (input[0]) {
                "park" -> park(car {
                    registration = input[1]
                    color = input[2]
                })
                "leave" -> leave(input[1].toInt())
                "create" -> create(input[1].toInt())
                "status" -> printStatus()
                "reg_by_color" -> filter(FilteringMode.REG_BY_COLOR, input[1])
                "spot_by_color" -> filter(FilteringMode.SPOT_BY_COLOR, input[1])
                "spot_by_reg" -> filter(FilteringMode.SPOT_BY_REG, input[1])
                "exit" -> return false
            }
        } catch (_: Exception) {
            println("Invalid input.")
        }
        return true
    }

    private fun withLot(action: (Array<Car?>) -> Unit) {
        parkingSpaces?.let(action) ?: println("Sorry, a parking lot has not been created.")
    }

    private fun park(car: Car) = withLot { lot ->
        val space = lot.indexOf(null)
        if (space != -1) {
            lot[space] = car
            println("${car.color} car parked in spot ${space + 1}.")
        } else {
            println("Sorry, the parking lot is full.")
        }
    }

    private fun leave(space: Int) = withLot { lot ->
        val index = space - 1
        if (index !in lot.indices) {
            println("There is no spot $space.")
        } else if (lot[index] != null) {
            lot[index] = null
            println("Spot $space is free.")
        } else {
            println("There is no car in spot $space.")
        }
    }

    private fun create(spots: Int) {
        parkingSpaces = arrayOfNulls(spots)
        println("Created a parking lot with $spots spots.")
    }

    private fun printStatus() = withLot { lot ->
        if (lot.all { it == null }) {
            println("Parking lot is empty.")
            return@withLot
        }

        lot.forEachIndexed { index, car ->
            if (car != null) println("${index + 1} $car")
        }
    }

    private fun filter(mode: FilteringMode, condition: String) = withLot { lot ->
        val result = when (mode) {
            FilteringMode.REG_BY_COLOR -> {
                lot.mapNotNull { if (it?.color.equals(condition, true)) it?.registration else null }
            }
            FilteringMode.SPOT_BY_COLOR -> {
                lot.mapIndexedNotNull { i, car -> if (car?.color.equals(condition, true)) i + 1 else null }
            }
            FilteringMode.SPOT_BY_REG -> {
                lot.mapIndexedNotNull { i, car -> if (car?.registration.equals(condition, true)) i + 1 else null }
            }
        }

        if (result.isNotEmpty()) {
            println(result.joinToString())
        } else {
            val criteria = if (mode == FilteringMode.SPOT_BY_REG) "registration number" else "color"
            println("No cars with $criteria ${condition.uppercase()} were found.")
        }
    }
}