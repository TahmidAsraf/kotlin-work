// Task 7.7.1: statistics functions

/*
fun median(data: List<Float>): Float {  //gets list of numbers and returns a float in the func
    val sorted = data.sorted() // creates sorted list
    val middle = sorted.size / 2 // finds middle value

    return if (sorted.size % 2 == 0) { // determines if theres an even number of values
        (sorted[middle - 1] + sorted[middle]) / 2 // if even, then find middle between two middle numbers
    }
    else {
        sorted[middle] // odd list so middle number is median
    }
}

fun displayStats(data: List<Float>) {
    println("Minimum: ${data.minOrNull()}")
    println("Maximum: ${data.maxOrNull()}")
    println("Mean: ${data.average()}")
    println("Median: ${median(data)}")
}
*/