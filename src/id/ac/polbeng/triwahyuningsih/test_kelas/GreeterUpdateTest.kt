package id.ac.polbeng.triwahyuningsih.test_kelas

fun main() {
    val greeter = GreeterUpdate()

    // Panggil greet() tanpa parameter
    greeter.greet()   // Output: Hello object world!

    // Ubah text lalu panggil greet(name)
    greeter.text = "Hi"
    greeter.greet("Samuel")   // Output: Hi Anton
    greeter.greet("Budi")    // Output: Hi Budi

    // Ubah text lagi lalu test with_ret_val(name)
    greeter.text = "Hello programmer"
    println(greeter.with_ret_val("Dono"))   // Output: Hello programmer Dono
}
