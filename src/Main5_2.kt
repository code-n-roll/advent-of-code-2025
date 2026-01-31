import java.io.File
import kotlin.io.forEachLine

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

    /**
     * 1. sort by start
     * 2. take interval
     * 3. if doesn't overlap -> push to merged
     * 4. else overlap -> update current end by maxOf(cur.end, next.end)
     * 5. accumulate diffs of all ranges
     */
    val sorted = ranges.sortedBy { it.first }.toMutableList()
    val merged = mutableListOf<Pair<Long, Long>>()
    var l = 0
    while (l < sorted.size) {
        var r = l+1
        while (r < sorted.size) {
            val next = sorted[r]
            val isOverlap = sorted[l].second >= next.first
            if (isOverlap) {
                sorted[l] = sorted[l].first to maxOf(sorted[l].second, next.second)
                r++
                if (r >= sorted.size) {
                    merged += sorted[l]
                    l = r
                }
            } else {
                merged += sorted[l]
                l = r
                break
            }
        }
    }

    println("ranges = $ranges")
    println("merged = $merged")
    println("answer = ${merged.fold(0L) { acc, next -> acc + next.second - next.first + 1 }}")
}
