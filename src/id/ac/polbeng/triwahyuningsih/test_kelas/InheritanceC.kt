package id.ac.polbeng.triwahyuningsih.test_kelas
open class Teacher {

    open fun teach() {
        println("Teaching...")
    }

    fun info() {
        println("I am a Teacher")
    }
}

class MathsTeacher : Teacher() {

    override fun teach() {
        println("Teaching Maths...")
    }
}