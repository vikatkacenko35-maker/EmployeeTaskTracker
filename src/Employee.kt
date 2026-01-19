class Employee {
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
    private val fullName: String = "Unknown"
        get() = field
    private var  position: String = "Unknown"
        get() = field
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