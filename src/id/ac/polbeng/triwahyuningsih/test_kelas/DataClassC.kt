package id.ac.polbeng.triwahyuningsih.test_kelas

fun main() {

    val meri = Student("Meri", 20)
    val badu = meri.copy(name = "Badu")

    if (meri == badu)
        println("meri is equal to badu.")
    else
        println("meri is not equal to badu.")

    println("Hashcode meri: ${meri.hashCode()}")
    println("Hashcode badu: ${badu.hashCode()}")
}