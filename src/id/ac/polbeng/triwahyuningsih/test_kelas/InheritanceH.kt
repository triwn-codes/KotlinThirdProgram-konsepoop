package id.ac.polbeng.triwahyuningsih.test_kelas

open class Rectangle {
    open fun draw() {
        println("From Rectangle")
    }
}

interface Polygon {
    fun draw() {
        println("From Polygon")
    }
}

class Square : Rectangle(), Polygon {

    override fun draw() {
        super<Rectangle>.draw()
        super<Polygon>.draw()
    }
}