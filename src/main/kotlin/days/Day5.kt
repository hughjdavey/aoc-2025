package days

import xyz.hughjd.aocutils.Collections.split
import java.util.UUID

class Day5 : Day(5) {

    override fun partOne(): Any {
        val splits = inputList.split("")
        val freshRanges = splits[0].map {
            val dashIndex = it.indexOf('-')
            it.substring(0, dashIndex).toLong() to it.substring(dashIndex + 1).toLong()
        }
        val ingredientIds = splits[1].map { it.toLong() }
        return ingredientIds.count { freshRanges.any { (start, end) -> it in start..end} }
    }

    override fun partTwo(): Any {
        return doPartTwo(inputList)
    }

    // todo make this nicer
    fun doPartTwo(input: List<String>): Any {
        val splits = input.split("")
        val freshRanges = splits[0].map {
            val dashIndex = it.indexOf('-')
            Range(it.substring(0, dashIndex).toLong(), it.substring(dashIndex + 1).toLong())
        }

        val withoutFullOverlaps = freshRanges.toSet().filter { r1 -> freshRanges.toSet().none { r2 ->
            r1.id != r2.id && (r1.isFullyWithin(r2) )
        } }

        var removed = -1
        var disjoint = withoutFullOverlaps.sortedBy { it.start }
        var count = 0
        while (removed != 0 && count++ < 10) {
            removed = 0
            disjoint = disjoint.fold(listOf<Range>()) { disjointRanges, range ->
                val extendsToLeft = disjointRanges.find { it.extendsToLeft(range) }
                val extendsToRight = disjointRanges.find { it.extendsToRight(range) }

                if (extendsToLeft != null) {
                    removed++
                    disjointRanges.filter { it.id != extendsToLeft.id && it.id != range.id } + Range(extendsToLeft.start, range.end)
                } else if (extendsToRight != null) {
                    removed++
                    disjointRanges.filter { it.id != extendsToRight.id && it.id != range.id } + Range(range.start, extendsToRight.end)
                } else {
                    disjointRanges + range
                }
            }
        }
        return disjoint.sumOf { it.end - it.start + 1 }
    }

    data class Range(val start: Long, val end: Long) {

        val id: UUID = UUID.randomUUID()

        fun isFullyWithin(other: Range) = start >= other.start && end <= other.end

        fun extendsToLeft(other: Range) = start < other.start && (end >= other.start && end <= other.end)

        fun extendsToRight(other: Range) = end > other.end && (start >= other.start && start <= other.end)
    }
}
