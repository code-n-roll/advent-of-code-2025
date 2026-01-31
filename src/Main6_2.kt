import java.io.File
import kotlin.collections.forEach
import kotlin.io.forEachLine
import kotlin.math.pow

data class Operation(
    val operator: Char,
    val digitsCount: Int,
    val operatorIndex: Int,
)

fun main() {
    var answer = 0L
    val origin = mutableListOf<List<Char>>()
    File("src/input6.txt").forEachLine { row ->
        origin += row.toCharArray().toList()
    }

    val rowsCount = origin.size
    val colsCount = origin[rowsCount-1].size
    val operations = mutableListOf<Operation>()
    var start = 0
    var end = 0
    for (j in 0..< colsCount) {
        if (origin[rowsCount-1][j] in listOf('*','+')) {
            start = j
            end = start+1
            while (end < colsCount && origin[rowsCount-1][end] !in listOf('*','+')) {
                end += 1
            }
            operations += Operation(
                operator = origin[rowsCount - 1][start],
                digitsCount = (end - start) - 1,
                operatorIndex = start
            )
        }
    }

    for (operation in operations) {
        val endCol = operation.operatorIndex + operation.digitsCount - 1
        var localAnswer = 0L
        for (j in endCol downTo operation.operatorIndex) {
            var number = 0L
            var power = 0
            for (i in rowsCount-2 downTo 0) {
                if (origin[i][j] == ' ') continue
                number += origin[i][j].digitToInt() * 10.0.pow(power++).toLong()
            }
            println("number=$number")
            if (operation.operator == '+') {
                localAnswer += number
            } else {
                if (localAnswer == 0L) localAnswer = 1L
                localAnswer *= number
            }
        }
        println("localAnswer=$localAnswer")
        answer += localAnswer
    }

    origin.forEach { row ->
        println(row.joinToString(prefix = "[ ", postfix = " ]"))
    }
    println("---")
    println("info=$operations")
    println("answer=$answer")
}
