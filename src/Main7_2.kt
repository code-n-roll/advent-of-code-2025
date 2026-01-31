import java.io.File
import kotlin.io.forEachLine

/**
 * 1. build tree in characters
 * 2. build tree in memory
 * 3. dfs (mark visited and save subtreeAnswer, count when reach bottom)
 */

data class Position(
    val i: Int,
    val j: Int,
)

data class Visited(
    var isVisited: Boolean,
    var subtreeAnswer: Long,
)

fun main() {
    var answer = 0L
    val origin = mutableListOf<MutableList<Char>>()
    File("src/input7.txt").forEachLine { row ->
        origin += row.toCharArray().toMutableList()
    }

    val rows = origin.size
    val cols = origin[0].size

    val visited = List(rows) {
        MutableList(cols) { Visited(isVisited = false, subtreeAnswer = 0) }
    }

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

    val positions = mutableMapOf<Position, Int>()
    var index = 0
    for (i in 4..rows - 1 step 2) {
        for (j in 0..cols - 1) {
            if (origin[i][j] == '^') {
                index++
                positions[Position(i,j)] = index
            }
        }
    }

    dfs(origin, 2, cols/2, visited)

    println("answer=${visited[2][cols/2].subtreeAnswer}")
}

fun dfs(origin: MutableList<MutableList<Char>>, i: Int, j: Int, visited: List<MutableList<Visited>>): Long {
    val rows = origin.size
    val cols = origin[0].size
    if (i >= rows || j >= cols) {
        return 1L
    }

    if (visited[i][j].isVisited) return visited[i][j].subtreeAnswer

    if (origin[i][j] == '^') {
        val leftSubtreeAnswer = dfs(origin, i, j-1, visited)
        val rightSubtreeAnswer = dfs(origin, i, j+1, visited)
        visited[i][j].isVisited = true
        visited[i][j].subtreeAnswer = leftSubtreeAnswer + rightSubtreeAnswer
    } else if (origin[i][j] == '|') {
        return dfs(origin, i+1, j, visited)
    }
    return visited[i][j].subtreeAnswer
}
