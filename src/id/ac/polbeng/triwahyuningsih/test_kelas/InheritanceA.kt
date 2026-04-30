package id.ac.polbeng.triwahyuningsih.test_kelas

// Parent
open class Computer(
    val name: String,
    val brand: String
)

// Child
class Laptop(
    name: String,
    brand: String,
    val batteryLife: Double
) : Computer(name, brand) {

    fun info() {
        println("Name : $name")
        println("Brand : $brand")
        println("Battery Life : $batteryLife")
    }
}