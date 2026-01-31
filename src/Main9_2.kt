import java.io.File
import kotlin.io.forEachLine
import kotlin.math.abs

fun main() {
    var answer = 0L
    val points = mutableListOf<Point2D>()
    var maxX = -1
    var maxY = -1
    var minX = Int.MAX_VALUE
    var minY = Int.MAX_VALUE
    File("src/input9.txt").forEachLine { row ->
        val (x,y) = row.split(",")
        points += Point2D(x.toInt(),y.toInt())
        maxX = Math.max(x.toInt(), maxX)
        maxY = Math.max(y.toInt(), maxY)

        minX = Math.min(minX, x.toInt())
        minY = Math.min(minY, y.toInt())
    }
//    println("before: size=${points.size}, $points")

    for (i in 0..points.size-1) {
        points[i].x -= maxX
        points[i].y -= maxY
    }

    var chars = List(maxX+1) {
        MutableList(maxY+1) { '.' }
    }

    for (point in points) {
        chars[point.x][point.y] = '#'
    }

    for (row in chars) {
        println(row)
    }

    var maxSquare = 0L
    for (i in 0..points.size-1) {
        for (j in 0..points.size-1) {
            if (i == j) continue
            maxSquare = Math.max(maxSquare, (points[i] - points[j] + Point2D(1,1)).square)
        }
    }
//    println("answer=$maxSquare")
}
