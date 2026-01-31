import java.io.File
import kotlin.io.forEachLine
import kotlin.math.abs

data class Point2D(
    var x: Int,
    var y: Int,
) {
    val square: Long = x * y.toLong()

    operator fun plus(other: Point2D): Point2D {
        return Point2D(x + other.x, y + other.y)
    }

    operator fun minus(other: Point2D): Point2D {
        return Point2D(abs(x - other.x), abs(y - other.y))
    }
}

fun main() {
    var answer = 0L
    val points = mutableListOf<Point2D>()
    File("src/input9.txt").forEachLine { row ->
        val (x,y) = row.split(",")
        points += Point2D(x.toInt(),y.toInt())
    }
    println("before: size=${points.size}, $points")

    var maxSquare = 0L
    for (i in 0..points.size-1) {
        for (j in 0..points.size-1) {
            if (i == j) continue
            maxSquare = Math.max(maxSquare, (points[i] - points[j] + Point2D(1,1)).square)
        }
    }
    println("answer=$maxSquare")
}
