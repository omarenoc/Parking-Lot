package parking

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val parkingLot = ParkingLot()
    while (scanner.hasNextLine()) {
        val input = scanner.nextLine().split(" ")
        if(!parkingLot.performAction(input)) {
            break
        }
    }
}
