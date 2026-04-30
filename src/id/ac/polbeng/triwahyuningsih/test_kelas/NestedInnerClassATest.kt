package id.ac.polbeng.triwahyuningsih.test_kelas

fun main() {

    val outer = OuterA()
    println("Using outer object: ${outer.Inner().callMe()}")

    val inner = OuterA().Inner()
    println("Using inner object: ${inner.callMe()}")
}