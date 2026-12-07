// COMP2850 Portfolio: Week 4
// Triangle class

import kotlin.math.sqrt

class Triangle(val sideA: Double, val sideB: Double, val sideC: Double) {

    // Check if side lengths form a valid triangle
    init {
        require(sideA> 0 && sideB> 0 && sideC> 0 &&
                sideA< sideB + sideC &&
                sideB< sideA + sideC &&
                sideC< sideA + sideB) {
            "Invalid triangle"
        }
    }

    // finds the sum of all 3 sides
    val perimeter: Double
        
        get() = sideA + sideB + sideC

    // calculates half of the perimeter
    val semiPerimeter: Double
        get() = perimeter / 2.0

    // find area using Heron's formula
    val area: Double
        get() {
            val s = semiPerimeter
            val area = sqrt(s * (s - sideA) * (s - sideB) * (s - sideC))
            return area
        }

    //
    //give the side lengths in the required string format
    override fun toString(): String {
        return "Triangle($sideA, $sideB, $sideC)"
    }
}