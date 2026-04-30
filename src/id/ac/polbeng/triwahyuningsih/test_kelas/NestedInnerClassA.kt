package id.ac.polbeng.triwahyuningsih.test_kelas

class OuterA {

    val a = "Outside Nested class."

    inner class Inner {

        fun callMe(): String {
            return a // bisa akses outer
        }
    }
}