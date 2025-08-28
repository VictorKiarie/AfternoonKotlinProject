import java.util.Scanner

fun main() {
    val y = Scanner(System.`in`)

    println("Enter marks (0 -100): ")
    val marks = y.nextInt()

    val grade = when (marks){
        in 90..100 ->'A'
        in 80..89 ->'B'
        in 70..79 -> 'C'
        in 60..69 ->'D'
        in 40..59 ->'E'
        in 0..39 ->'E'
        else ->"Invalid Marks"
    }

    println("The garde is: $grade")
}