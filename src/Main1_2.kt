import java.io.File

fun main() {
    var dial = 50
    var answer = 0
    File("src/input1.txt").forEachLine { command ->
        val shift = command.substring(1).toInt()
        if (command[0] == 'R') {
            val next = dial + shift
            for (i in 1..shift) {
                val newAnswer = f(dial, true, i)
                answer += newAnswer
            }
            dial = next % 100
        } else {
            val next = dial - shift
            for (i in 1..shift) {
                val newAnswer = f(dial, false, i)
                answer += newAnswer
            }
            dial = next % 100
        }
    }
    println("answer=$answer")
}

private fun f(base: Int, isR: Boolean, shift: Int): Int {
    var dial = base
    var answer = 0
    if (isR) {
        dial = (dial + shift) % 100
    } else {
        dial = (dial - shift) % 100
    }
    if (dial == 0) {
        answer++
    }
    return answer
}