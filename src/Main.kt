class Student(val name: String) {
    private var gpa: Double = 0.0

    fun setGPA(newGpa: Double) {
        if (newGpa in 0.0..4.0) {
            gpa = newGpa
            println("GPA successfully updated to $gpa.")
        } else {
            println("Error: GPA must be between 0.0 and 4.0. Update failed.")
        }
    }

    fun getGPA(): Double {
        return gpa
    }
}

fun main() {
    val student = Student("Arif")

    student.setGPA(3.8)
    println("Current GPA: ${student.getGPA()}")

    student.setGPA(5.0)
    println("Final GPA: ${student.getGPA()}")
}