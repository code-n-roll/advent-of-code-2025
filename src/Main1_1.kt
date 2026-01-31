import java.io.File

fun main() {
    var dial = 50
    var answer = 0
    File("src/input1.txt").forEachLine { command ->
        val shift = command.substring(1).toInt()
        if (command[0] == 'R') {
            dial = (dial + shift) % 100
        } else {
            dial = (dial - shift) % 100
        }
        if (dial == 0) {
            answer++
        }
    }
    println("answer=$answer")
}