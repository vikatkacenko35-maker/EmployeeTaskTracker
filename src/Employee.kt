class Employee(private val fullName: String):ReportGenerator {
    override fun generateReport(): String{
        return "Информация о сотруднике:\nФИО: $fullName\nДолжность: $position\nСтаж: $yearsOfExperience"
    }
    var salary: Int = 12000
        get() = field
        private set(value){
            if (value < 0)
                println("Error! Значчение не может быть отрицательным")
            else
                field = value
        }
    fun updateSalary(value: Int) {
        salary = value
        println(salary)
    }
    fun getFullName(): String {
        return fullName
    }

    private var  position: String = "Unknown"
        get() = field
        set(value) { field = value }
    private var  yearsOfExperience: Int = 0
        get() = field
        set(value) {
            field = value.coerceIn(0,50)
        }
    fun updateyearsOfExperience(value: Int){
        yearsOfExperience = value
        println(yearsOfExperience)
    }

}