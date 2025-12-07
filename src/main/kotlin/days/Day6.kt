package days

import xyz.hughjd.aocutils.Strings.indicesOf

class Day6 : Day(6) {

    // drop the quotes i put either side of the input lines to stop intellij auto trimming on save and losing the spaces at the end of the lines
    private val input = inputList.map { it.drop(1).dropLast(1) }
    private val problemStartIndices = input.last().indicesOf { it == '+' || it == '*' }
    private val problems = problemStartIndices.windowed(2, 1).map { (start, end) ->
        input.map { it.substring(start, end).trimEnd() }
    }.plusElement(input.map { it.substring(problemStartIndices.last()).trimEnd() })

    override fun partOne(): Any {
        return problems.fold(0L) { acc, problem ->
            val operator = problem.last()
            val result = problem.dropLast(1).fold(if (operator == "+" ) 0L else 1L) { a, e ->
                if (operator == "+") a + e.trim().toInt() else a * e.trim().toInt()
            }
            acc + result
        }
    }

    override fun partTwo(): Any {
        return problems.fold(0L) { acc, problem ->
            val operator = problem.last()
            val digits = problem.dropLast(1)
            val highIndex = digits.maxOf { it.lastIndex }
            val numbers = (highIndex downTo 0)
                .map { i -> digits.map { it.elementAtOrElse(i) { 'x' } }.joinToString("") }
                .map { it.replace("x", "").trim().toInt() }

            val result = numbers.fold(if (operator == "+" ) 0L else 1L) { a, e ->
                if (operator == "+") a + e else a * e
            }
            acc + result
        }
    }
}
