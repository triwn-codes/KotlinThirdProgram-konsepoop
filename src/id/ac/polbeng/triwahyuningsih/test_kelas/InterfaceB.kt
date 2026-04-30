package id.ac.polbeng.triwahyuningsih.test_kelas

interface Named {
    val name: String
}

interface Person : Named {
    val firstName: String
    val lastName: String

    override val name: String
        get() = "$firstName $lastName"
}

data class EmployeeB(
    override val firstName: String,
    override val lastName: String,
    val position: String
) : Person