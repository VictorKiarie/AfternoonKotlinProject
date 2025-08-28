fun main() {
    //while loop
    //Incrementing
    var number = 20

    while (number <= 25){
        println("Number is $number ")
        number ++
    }

     //Decrementing
    var num = 105
    while (num >=100){
        println("Number is $num")
        num --
    }
    //For loop
    for (x in 1..5){
        println("Number :  $x")

    }

    for (v in 'A'.. 'D'){
        if ( v.code == 3){
            continue
        }

        println("Letter : $v")


    }




}