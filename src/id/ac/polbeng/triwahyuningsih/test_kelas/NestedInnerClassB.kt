package id.ac.polbeng.triwahyuningsih.test_kelas

interface Human {
    fun think()
}

fun main() {

    val programmer: Human = object : Human {

        override fun think() {
            print("I am an example of Anonymous Inner Class")
        }
    }

    programmer.think()
}