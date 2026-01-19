fun main(){
    val employee = Employee()
    employee.updateSalary(-21000)
    employee.updateyearsOfExperience(51)
    val task1 = Task("ex1", "itsex1", Priority.low, true )
    val task2 = Task("ex1", "itsex1", Priority.low, true )
    val task21 = Task("ex1", "itsex1", Priority.low, true )
    val copyex1 = task1.copy(priority = Priority.medium)
    println(task1)
    println(copyex1)
    println(task1.toString())
    println(task1.hashCode())
    println(task1.equals(copyex1))
    val task3 = Task("ex3", "itsex1", Priority.low, false )
}
abstract class Department(){

}