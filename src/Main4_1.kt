import java.io.File
import kotlin.io.forEachLine
import kotlin.math.pow

fun main() {
    var answer = 0L
    var array = arrayListOf<List<Char>>()
    File("src/input4.txt").forEachLine { row ->
        array.add(row.toCharArray().toList())
    }
    val rows = array.size
    val cols = array[0].size
    array.forEachIndexed { i, list ->
        list.forEachIndexed { j, element ->
            if (element == '.') {
                return@forEachIndexed
            }
            var counter = 0
            if (i+1 < rows && array[i+1][j] == '@') counter++
            if (i-1 > -1 && array[i-1][j] == '@') counter++
            if (j+1 < cols && array[i][j+1] == '@') counter++
            if (j-1 > -1 && array[i][j-1] == '@') counter++
            if (i+1 < rows && j+1 < cols && array[i+1][j+1] == '@') counter++
            if (i-1 > -1 && j-1 > -1 && array[i-1][j-1] == '@') counter++
            if (i+1 < rows && j-1 > -1 && array[i+1][j-1] == '@') counter++
            if (i-1 > -1 && j+1 < cols && array[i-1][j+1] == '@') counter++

            if (counter < 4) {
                answer++
            }
        }
    }

    println("answer = $answer")
}