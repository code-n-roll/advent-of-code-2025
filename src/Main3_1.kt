import java.io.File
import kotlin.io.forEachLine

fun main() {
    var answer = 0L
    File("src/input3.txt").forEachLine { bank ->
        val l = 0
        var max = 0
        var maxPos = 0
        var max2 = 0
        var max2Pos = 0
        for (i in 0..<bank.length-1) {
            if (bank[i].digitToInt() > max) {
                max = bank[i].digitToInt()
                maxPos = i
            }
        }
        for (i in bank.length-1 downTo (maxPos + 1).coerceAtLeast(0)) {
            if (bank[i].digitToInt() > max2) {
                max2 = bank[i].digitToInt()
                max2Pos = i
            }
        }
        println("bank = $bank, max = $max, maxPos = $maxPos, max2 = $max2, max2Pos = $max2Pos, value = ${max * 10 + max2}")
        answer += max * 10 + max2
    }
    println("answer=$answer")
}