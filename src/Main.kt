fun main(){
    val task1 = Task("ex1", "itsex1", Priority.low, true )
    val employee1 = Employee("Vika", task1)
    val task3 = Task("ex3", "itsex1", Priority.low, false )
    val employee2 = Employee("Sasha", task3)
    val task2 = Task("ex1", "itsex6", Priority.low, true )
    employee1.assignTask(task2)
    employee1.assignTask(task3)
    employee1.updateSalary(-21000)
    employee1.updateyearsOfExperience(51)



    val task21 = Task("ex1", "itsex1", Priority.low, true )
    val copyex1 = task1.copy(priority = Priority.medium)
    println(task1)
    println(copyex1)
    println(task1.toString())
    println(task1.hashCode())
    println(task1.equals(copyex1))

    class DevelopmentDepartment(departmentName: String) : Department(departmentName), ReportGenerator{
        override fun printDepartmentGoal(){
            println("Писать чистый код")
        }
        override fun generateReport(): String{
            return "Информация оботделе:\n Имя: $departmentName\n Цель: ${printDepartmentGoal()}"
        }
    }
    class TestingDepartment(departmentName: String) : Department(departmentName), ReportGenerator{
        override fun printDepartmentGoal(){
            println("Находить все баги")
        }
        override fun generateReport(): String{
            return "Информация оботделе:\n Имя: $departmentName\n Цель: ${printDepartmentGoal()}"
        }
    }
    val develop = DevelopmentDepartment("Разработка")
    develop.printDepartmentGoal()
    val test = TestingDepartment("Тестировщики")
    test.printDepartmentGoal()
    val reports: List<ReportGenerator> = listOf(
        employee1,
        develop,
        employee2,
        test
    )
    println()
    for(i in reports){
        println(i.generateReport())
        println()
    }
}
abstract class Department(val departmentName: String){
    abstract fun printDepartmentGoal()
}