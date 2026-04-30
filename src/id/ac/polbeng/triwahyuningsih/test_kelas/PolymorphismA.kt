package id.ac.polbeng.triwahyuningsih.test_kelas

fun printNumber(n: Number) {
    println("Using printNumber(Number)")
    println("$n\n")
}

fun printNumber(n: Int) {
    println("Using printNumber(Int)")
    println("$n\n")
}

fun printNumber(n: Double) {
    println("Using printNumber(Double)")
    println("$n\n")
}

fun printNumber(n: Int, str: String) {
    println("Using printNumber(Int, String)")
    println(str + n.toString() + "\n")
}

fun main() {
    val a: Number = 99
    val b = 1
    val c = 3.1

    printNumber(a)
    printNumber(b)
    printNumber(c)
    printNumber(b, "Overloading function ")
}
