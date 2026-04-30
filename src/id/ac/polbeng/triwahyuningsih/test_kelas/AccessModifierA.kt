package id.ac.polbeng.triwahyuningsih.test_kelas

open class Mahasiswa(var nama: String, var nrp: Int) {

    open fun info() {
        println("$nama\n$nrp")
    }

    override fun toString(): String {
        return "Mahasiswa{nama=$nama, nrp=$nrp}"
    }
}

class KetuaHima(
    nama: String,
    nrp: Int,
    val jurusan: String
) : Mahasiswa(nama, nrp) {

    override fun info() {
        println("$nama\n$nrp\n$jurusan")
    }
}