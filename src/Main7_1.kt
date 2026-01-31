import java.io.File
import kotlin.io.forEachLine

fun main() {
    var answer = 0L
    val origin = mutableListOf<MutableList<Char>>()
    File("src/input7.txt").forEachLine { row ->
        origin += row.toCharArray().toMutableList()
    }

    val rows = origin.size
    val cols = origin[0].size
    for (i in 0..rows-1) {
        for (j in 0..cols-1) {
            if (origin[i][j] == 'S') {
                origin[i+1][j] = '|'
            } else if (i+1 < rows && origin[i][j] == '|' && origin[i+1][j] == '^') {
                origin[i+1][j-1] = '|'
                origin[i+1][j+1] = '|'
                answer++
            } else if (i+1 < rows && origin[i][j] == '|' && origin[i+1][j] == '.') {
                origin[i+1][j] = '|'
            }
        }
    }

    origin.forEach { row ->
        println(row.joinToString(prefix = "[ ", postfix = " ]"))
    }
    println("answer=$answer")
}
