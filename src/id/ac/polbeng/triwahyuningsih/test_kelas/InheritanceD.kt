package id.ac.polbeng.triwahyuningsih.test_kelas

open class EmployeeD {
    open val baseSalary: Int = 3000000
}

class Programmer : EmployeeD() {
    override val baseSalary: Int = 5000000
}

class SoftwareEngineer : EmployeeD() {
    override val baseSalary: Int = 6000000
}

class ProjectManager : EmployeeD() {
    override val baseSalary: Int = 8000000
}