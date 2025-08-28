import java.util.Scanner

fun main() {
    var read = Scanner(System. `in`)

    println("Enter your firstname :")
    var firstname = readln()
    println("My firstname is $firstname")

    println("How old are you ?(in yrs)")
    var age = read.nextInt()
    println("Age : $age years old")

    println("Enter weight in kg :")
    var weight = read.nextDouble()
    println("Weight : $weight kg")

}