fun main() {
    //Standard-library Functions/Inbuilt Functions
    var number = Math.sqrt(81.0)
    println("The squareroot is $number")

    Student()
    device()
    employee(firstname = "Mary",age = 34, salary =80000.0)
    employee(firstname = "Hassan",age = 40, salary =80000.0)
    employee(firstname = "Vincent",age = 50, salary =80000.0)
    employee(firstname = "  Bruce",age = 30, salary =80000.0)

}

//User-Defined Functions...written outside the main function
fun Student (){
    println("Victor")

}

//Parameter/Variable and Arguments/Value
fun device(){
    println("Laptop")

}

fun employee(firstname:String,age: Int,salary:Double){
    println("$firstname $age $salary")
}