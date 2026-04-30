package id.ac.polbeng.triwahyuningsih.test_kelas

fun main() {

    val budi = Mahasiswa("Budi Gunawan", 1106123)
    val anton = KetuaHima("Anton", 1106789, "Teknik Informatika")

    println(anton.toString())
    println()

    anton.info()
    println("Jenis Kelas = ${anton.javaClass.simpleName}")
    println()

    budi.info()
    println("Jenis Kelas = ${budi.javaClass.simpleName}")

    val ucok = KetuaHima("Ucok", 1105239, "Teknik Elektro")
    println()
    ucok.info()
    println("Jenis Kelas = ${ucok.javaClass.simpleName}")
}