package id.ac.polbeng.triwahyuningsih.test_kelas

fun main() {
    val person = NewPerson()
    person.age = -5 // boleh

    val checked = CheckedPerson()
    checked.age = -5 // error
}
