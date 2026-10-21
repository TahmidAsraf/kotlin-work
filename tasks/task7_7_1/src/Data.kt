// Task 7.7.1: data handling functions

import kotlin.io.path.Path
import kotline.io.path.forEachLine

fun readData(filename: string ) = buildList{
    Path(filename).forEachLine {
        add(it.toFloat)
    }
}