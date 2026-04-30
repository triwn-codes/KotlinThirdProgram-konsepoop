package id.ac.polbeng.triwahyuningsih.test_kelas

fun main() {
    val programmer = Programmer()
    val se = SoftwareEngineer()
    val pm = ProjectManager()

    println("Programmer: ${programmer.baseSalary}")
    println("Software Engineer: ${se.baseSalary}")
    println("Project Manager: ${pm.baseSalary}")
}