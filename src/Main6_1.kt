import java.io.File
import kotlin.io.forEachLine

fun main() {
    var answer = 0L
    val matrix = mutableListOf<List<String>>()
    File("src/input6.txt").forEachLine { row ->
        val symbols = row.split(Regex("[^0-9+*]+")).filter { it.isNotEmpty() }
        matrix.add(symbols)
    }

    val rows = matrix.size
    val cols = matrix[0].size
    for (col in 0..cols-1) {
        var localAnswer = 0L
        for (row in 0..rows-2) {
            if (matrix[rows-1][col] == "+") {
                localAnswer += matrix[row][col].toLong()
            } else {
                if (localAnswer == 0L) localAnswer = 1L
                localAnswer *= matrix[row][col].toLong()
            }
        }
        answer += localAnswer
    }
    matrix.forEach { row ->
        println(row.joinToString(prefix = "[ ", postfix = " ]"))
    }
    println("answer=$answer")
}
