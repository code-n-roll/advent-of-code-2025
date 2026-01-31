import java.io.File
import kotlin.io.forEachLine
import kotlin.math.pow

fun main() {
    var answer = 0L
    var ranges = mutableListOf<Pair<Long,Long>>()
    val ids = mutableListOf<Long>()
    var isSecondPart = false
    File("src/input5.txt").forEachLine { row ->
        if (row.isEmpty()) {
            isSecondPart = true
            return@forEachLine
        }
        if (isSecondPart) {
            ids.add(row.toLong())
        } else {
            val (start, end) = row.split("-")
            ranges.add(start.toLong() to end.toLong())
        }
    }

    ids@ for (id in ids) {
        for (range in ranges) {
            val (start, end) = range
            if (id in start..end) {
                answer++
                println("$id -> $range")
                continue@ids
            }
        }
    }

    println("answer = $answer, ranges = $ranges, ids = $ids")
}
