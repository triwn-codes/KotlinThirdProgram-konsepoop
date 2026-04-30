package id.ac.polbeng.triwahyuningsih.test_kelas

class Outer {

    val a = "Outside Nested class."

    class Nested {

        val b = "Inside Nested class."

        fun callMe(): String {
            return "Function call from inside Nested class."
        }
    }
}