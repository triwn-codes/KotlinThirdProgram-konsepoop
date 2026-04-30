package id.ac.polbeng.triwahyuningsih.test_kelas

fun main() {

    val emp = EmployeeA(1101, "Jono", 25)

    println("Id : ${emp.id}, Nama : ${emp.name}, Umur : ${emp.age}")

    // Ini akan error (sesuai modul)
    emp.age = -1
}