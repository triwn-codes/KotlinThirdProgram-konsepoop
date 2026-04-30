package id.ac.polbeng.triwahyuningsih.test_kelas

abstract class Vehicle(
    val name: String,
    val color: String,
    val weight: Double
) {

    abstract var maxSpeed: Double

    abstract fun start()
    abstract fun stop()
    abstract fun sound()

    fun displayDetails() {
        println("Name: $name, Color: $color, Weight: $weight, Max Speed: $maxSpeed")
    }
}

class Car(
    name: String,
    color: String,
    weight: Double,
    override var maxSpeed: Double
) : Vehicle(name, color, weight) {

    override fun start() {
        println("Car Started")
    }

    override fun stop() {
        println("Car Stopped")
    }

    override fun sound() {
        println("Brum...brum...!")
    }
}

class Motorcycle(
    name: String,
    color: String,
    weight: Double,
    override var maxSpeed: Double
) : Vehicle(name, color, weight) {

    override fun start() {
        println("Bike Started")
    }

    override fun stop() {
        println("Bike Stopped")
    }

    override fun sound() {
        println("Preng...preng...!")
    }
}