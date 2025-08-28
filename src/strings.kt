fun main() {
    var school = "eMobilis"
    var firstname = "victor"
    var greeting  =  "Hello"

   //String concatenation
    println(school)
    println(school[1])
    println(school.uppercase())
    println(school.lowercase())
    println(school.length)
    println(greeting + firstname)
    println(greeting + " " + firstname)


    println("My name is" +  " "  + firstname + ".I study at" + " "  + school)

    //String Interpolation
    println("My name is $firstname. I study at $school")



}