import java.io.File
import kotlin.collections.forEach
import kotlin.io.forEachLine
import kotlin.math.pow

/**
 * 1. read numbers/operators as matrix of strings
 * 2. read col from top end to bottom end
 * 3. find max length number in col
 * 4. allocate new matrix and fill empty with zeros
 * 5. go through new allocated matrix from top end to bottom end form number and apply operation
 * 6. repeat 2-5 and sum up
 */

fun main() {
    var answer = 0L
    val matrix = mutableListOf<List<String>>()
    val origin = mutableListOf<List<Char>>()
    File("src/input6_test.txt").forEachLine { row ->
        val symbols = row.split(Regex("[^0-9+*]+")).filter { it.isNotEmpty() }
        matrix += symbols
        origin += row.toCharArray().toList()
    }

    val matrix2 = mutableListOf<MutableList<String>>()
    var rows = matrix.size
    var cols = matrix[0].size
    for (col in 0 ..< cols) {
        val column = mutableListOf<String>()
        for (row in 0 ..< rows) {
            column += matrix[row][col]
        }
        matrix2 += column
    }

    matrix2.forEachIndexed { i, cols ->
        val maxL = cols.maxBy { it.length }.length
        cols.forEachIndexed { j, col ->
            if (j == cols.size-1) return@forEachIndexed
            if (i % 2 == 0) {
                matrix2[i][j] = matrix2[i][j].padStart(maxL, 'o')
            } else {
                matrix2[i][j] = matrix2[i][j].padEnd(maxL, 'o')
            }
        }
    }

    val matrix3 = mutableListOf<MutableList<Char>>()
    matrix2.forEach { cols ->
        cols.forEachIndexed { i, col ->
            if (i == cols.size-1) return@forEachIndexed
            val digits = col.split(Regex("")).filter { it.isNotEmpty() }.map { it[0] }.toMutableList()
            matrix3 += digits
        }
    }

    rows = matrix3.size
    cols = matrix3[0].size
    var shift = 0
    while (shift < rows) {
        var localAnswer = 0L
        for (k in cols-1 downTo 0) {
            var number = 0L
            var power = 0
            for (i in shift-1+cols downTo shift) {
                if (matrix3[i][k] == 'o') continue
                number += (matrix3[i][k].code - '0'.code) * 10.0.pow(power++).toLong()
            }
            if (matrix2[shift/cols][matrix2.size-1] == "+") {
                localAnswer += number
            } else {
                if (localAnswer == 0L) localAnswer = 1L
                localAnswer *= number
            }
        }
        println("localAnswer=$localAnswer")
        answer += localAnswer
        shift += cols
    }

//    val matrix4 = mutableListOf<MutableList<Char>>()
//    rows = matrix3.size
//    cols = matrix3[0].size
//    for (col in 0 ..< cols) {
//        val column = mutableListOf<Char>()
//        for (row in rows-1 downTo 0) {
//            column.add(matrix3[row][col])
//        }
//        matrix4.add(column)
//    }

    matrix.forEach { row ->
        println(row.joinToString(prefix = "[ ", postfix = " ]"))
    }
    println("---")
    matrix2.forEach { row ->
        println(row.joinToString(prefix = "[ ", postfix = " ]"))
    }
    println("---")
    matrix3.forEach { row ->
        println(row.joinToString(prefix = "[ ", postfix = " ]"))
    }
//    println("---")
//    matrix4.forEach { row ->
//        println(row.joinToString(prefix = "[ ", postfix = " ]"))
//    }
    println("answer=$answer")
}
