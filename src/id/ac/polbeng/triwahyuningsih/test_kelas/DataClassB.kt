package id.ac.polbeng.triwahyuningsih.test_kelas

fun main() {

    val boni = Student("Boni", 21)
    val newBoni = Student("Boni", 21)
    val meri = Student("Meri", 20)

    if (boni == newBoni)
        println("boni is equal to newBoni.")
    else
        println("boni is not equal to newBoni.")

    if (boni == meri)
        println("boni is equal to meri.")
    else
        println("boni is not equal to meri.")

    println("Hashcode boni: ${boni.hashCode()}")
    println("Hashcode newBoni: ${newBoni.hashCode()}")
    println("Hashcode meri: ${meri.hashCode()}")
}