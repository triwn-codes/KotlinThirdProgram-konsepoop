package id.ac.polbeng.triwahyuningsih.test_kelas

interface MyInterface {

    var str: String

    fun demo()

    fun func() {
        println("Hello")
    }
}

class MyClass : MyInterface {

    override var str: String = "Rekayasa Perangkat Lunak"

    override fun demo() {
        println("Demo Function")
    }
}