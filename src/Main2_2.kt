import java.io.File

fun main() {
    File("src/input2.txt").forEachLine { input ->
        val ranges = input.split(",")
        var answer = 0L
        for (range in ranges) {
            val (first, second) = range.split("-")
            val start = first.toLong()
            val end = second.toLong()
            println("$range -> $start, $end")
            for (number in start..end) {
                val s = number.toString()

                for (chunkSize in 1..5) {
                    val parts = s.chunked(chunkSize)
                        .map { it.toLong() }

                    if (parts.any { it == 0L }) continue

                    val uniqueParts = parts.toSet()
                    val hasBlockNotChunkedSize = uniqueParts
                        .any { it.toString().length != chunkSize }
                    if (hasBlockNotChunkedSize) continue

                    if (parts.size >= 2 && uniqueParts.size == 1) {
                        answer += number
                        println("odd chunked number=$number, parts=$parts, uniqueParts=$uniqueParts")
                        break
                    }
                }
            }
        }
        println("answer=$answer")
    }
}
