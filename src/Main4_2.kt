import java.io.File
import kotlin.io.forEachLine
import kotlin.math.pow

fun main() {
    var answer = 0L
    var array = ArrayList<CharArray>()
    File("src/input4.txt").forEachLine { row ->
        array.add(row.toCharArray())
    }
    val rows = array.size
    val cols = array[0].size
    while (true) {
        var removed = false
        for (i in 0..<rows) {
            for (j in 0..<cols) {
                if (array[i][j] == '.') {
                    continue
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
                    array[i][j] = '.'
                    removed = true
                    answer++
                }
            }
        }
        if (!removed) {
            break
        }
    }

    for (list in array) {
        println(list)
    }

    println("answer = $answer")
}
