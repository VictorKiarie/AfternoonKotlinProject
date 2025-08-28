open class shape{
    open fun draw(){

        println("Drawing a shape")
    }

}

class rectangle:shape(){
    override fun draw(){
        println("Drawing a rectangle")
    }

}

fun main() {
    var s = shape()

    var r = rectangle()
}