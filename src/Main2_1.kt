import java.io.File

fun main() {
    File("src/input2.txt").forEachLine { input ->
        val ranges = input.split(",")
        var answer = 0L
        for (range in ranges) {
            val (first, second) = range.split("-")
            val start = first.toLong()
            val end = second.toLong()
//            println("$range -> $start, $end")
            for (i in start..end) {
                val s = i.toString()
                if (s.length % 2 == 0) {
                    // isEven
                    val first = s.substring(0, s.length/2)
                    val second = s.substring(s.length/2)
                    var isEqual = true
                    for (i in 0 ..< s.length/2) {
                        if (first[i] != second[i]) {
                            isEqual = false
                            break
                        }
                    }
                    if (isEqual) {
//                        println("i=$i")
                        answer += i
                    }
                }
            }
        }
        println("answer=$answer")
    }
}