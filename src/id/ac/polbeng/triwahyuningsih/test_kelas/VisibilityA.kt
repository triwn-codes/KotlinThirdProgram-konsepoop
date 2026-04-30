package id.ac.polbeng.triwahyuningsih.test_kelas

// ================= PRIVATE =================
private class PrivateExample {

    private val i = 1

    private fun doSomething() {
        println("Private Access : $i")
    }

    fun callDoSomething() {
        doSomething()
    }
}

// ================= PROTECTED =================
open class C {

    protected val i = 1
}

class D : C() {

    fun getValue(): Int {
        println("Protected Access")
        return i
    }
}

// ================= INTERNAL =================
class InternalExample {

    internal val i = 1

    internal fun doSomething() {
        println("Internal Access : $i")
    }
}

// ================= PUBLIC =================
class PublicExample {

    val i = 1

    fun doSomething() {
        println("Public Access : $i")
    }
}

// ================= MAIN =================
fun main() {

    // Private
    val objPrivate = PrivateExample()
    objPrivate.callDoSomething()

    // Protected
    val objProtected = D()
    println("Protected Value: ${objProtected.getValue()}")

    // Internal
    val objInternal = InternalExample()
    objInternal.doSomething()

    // Public
    val objPublic = PublicExample()
    objPublic.doSomething()
}