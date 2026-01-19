import javax.print.attribute.standard.JobPriority
data class Task(val title: String,
                val description: String,
                var priority: Priority ,
    var isCompleted: Boolean = false)
