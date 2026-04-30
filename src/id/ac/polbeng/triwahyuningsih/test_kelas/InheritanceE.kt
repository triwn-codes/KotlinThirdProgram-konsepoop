package id.ac.polbeng.triwahyuningsih.test_kelas

open class NewPerson {
    open var age: Int = 1
}

class CheckedPerson : NewPerson() {
    override var age: Int = 1
        set(value) {
            field = if (value > 0) value
            else throw IllegalArgumentException("Age cannot be negative")
        }
}