// Task 7.7.1: statistics functions


fun median(Data: list<Float>) : Float{  //gets list of numbers and returns a float in the func
    val sorted = Data.sorted() // creates sorted lisrt
    val middle = sorted.size / 2 // finds middle value

    return if (sorted.size %2 ==0) { // determines if theres an even umber of values
        (sorted[middle -1] +sorted[middle])/ 2 // if even, then find middle between two middle numbers
    }

    else{
        sorted[middle] // odd list so middle number is mediwan
    }
}

fun DisplayStats(Data: List<Float>){
    println("Minimum: ${Data.minOrNUll()}")
    println("Maximum: ${Data.maxOrNUll()}")
    println("Mean: ${Data.average()}")
    println("Median: ${median(data)}")
}