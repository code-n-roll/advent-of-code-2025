import java.io.File
import kotlin.io.forEachLine
import kotlin.math.pow

fun main() {
    var answer = 0L
    File("src/input3.txt").forEachLine { bank ->
        val maxPosToMax = mutableMapOf<Int, Int>()
        val start = bank.length - 12
        var maxPos = -1
        for (i in 0..11) {
            var max = 0
            for (j in maxPos+1 .. start + i) {
                if (bank[j].digitToInt() > max) {
                    max = bank[j].digitToInt()
                    maxPos = j
                }
            }
            maxPosToMax[maxPos] = max
        }
        var number = 0L
        maxPosToMax.values.forEachIndexed { index, digit ->
            number += digit * 10.0.pow(11-index).toLong()
        }
        answer += number
        println("maxToPos=$maxPosToMax -> $number")
    }
    println("answer = $answer")
}