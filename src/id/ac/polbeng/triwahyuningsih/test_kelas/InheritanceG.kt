package id.ac.polbeng.triwahyuningsih.test_kelas

open class Base(val name: String) {

    init {
        println("Initializing Base")
    }

    open val size: Int = name.length.also {
        println("Size in Base: $it")
    }
}

class Derived(name: String, val lastName: String) :
    Base(name.capitalize().also { println("Arg Base: $it") }) {

    init {
        println("Initializing Derived")
    }

    override val size: Int = (super.size + lastName.length).also {
        println("Size in Derived: $it")
    }
}