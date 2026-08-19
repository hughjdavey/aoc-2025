package days

import xyz.hughjd.aocutils.Coords.Coord

class Day7 : Day(7) {

    override fun partOne(): Any {
        var tachyonIndices = setOf(inputList.first().indexOf('S'))
        var splits = 0
        for (row in inputList.indices) {
            if (row == inputList.lastIndex) break
            tachyonIndices = tachyonIndices.flatMap {
                if (inputList[row + 1][it] == '.') listOf(it) else {
                    splits++
                    listOf(it - 1, it + 1)
                }
            }.toSet()
        }
        return splits
    }

    // really helped by this thread https://old.reddit.com/r/adventofcode/comments/1pgb377/2025_day_7_part_2_hint
    override fun partTwo(): Any {
        val pointsReached = mutableMapOf<Coord, Long>(Coord(inputList.first().indexOf('S'), 0) to 1)
        for (row in inputList.indices) {
            val currentRow = pointsReached.filter { it.key.y == row }
            currentRow.forEach { (coord, count) ->
                val coordDown = coord.plusY(1)
                val nextRow = if (inputList[coord.y][coord.x] == '.') listOf(coordDown) else listOf(coordDown.plusX(-1), coordDown.plusX(1))
                nextRow.forEach { pointsReached[it] = (pointsReached[it] ?: 0) + count }
            }
        }
        return pointsReached.filter { it.key.y == inputList.lastIndex }.values.sum()
    }
}
