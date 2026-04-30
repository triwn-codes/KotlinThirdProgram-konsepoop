package id.ac.polbeng.triwahyuningsih.test_kelas
fun main() {

    val car = Car("Ferrari", "Red", 1500.0, 300.0)
    val motor = Motorcycle("Ducati", "Red", 170.0, 270.0)

    car.displayDetails()
    motor.displayDetails()

    car.start()
    car.sound()
    car.stop()

    motor.start()
    motor.sound()
    motor.stop()
}