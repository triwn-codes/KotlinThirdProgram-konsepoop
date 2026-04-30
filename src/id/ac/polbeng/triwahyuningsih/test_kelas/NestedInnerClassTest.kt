package id.ac.polbeng.triwahyuningsih.test_kelas

fun main() {

    // akses nested class
    println(Outer.Nested().b)

    val nested = Outer.Nested()
    println(nested.callMe())
}