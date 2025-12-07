package days

import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.core.Is.`is`
import org.junit.jupiter.api.Test

class Day5Test {

    private val day = Day5()

    @Test
    fun testPartOne() {
        assertThat(day.partOne(), `is`(3))
    }

    @Test
    fun testPartTwo() {
        assertThat(day.partTwo(), `is`(14L))
    }

    @Test
    fun testRange() {
        val range = Day5.Range(2, 8)
        assertThat(range.isFullyWithin(Day5.Range(0, 10)), `is`(true))
        assertThat(range.isFullyWithin(Day5.Range(2, 10)), `is`(true))
        assertThat(range.isFullyWithin(Day5.Range(2, 8)), `is`(true))

        assertThat(range.extendsToLeft(Day5.Range(4, 6)), `is`(false))
        assertThat(range.extendsToLeft(Day5.Range(4, 8)), `is`(true))
        assertThat(range.extendsToLeft(Day5.Range(4, 10)), `is`(true))
        assertThat(range.extendsToLeft(Day5.Range(2, 10)), `is`(false))

        assertThat(range.extendsToRight(Day5.Range(4, 6)), `is`(false))
        assertThat(range.extendsToRight(Day5.Range(2, 6)), `is`(true))
        assertThat(range.extendsToRight(Day5.Range(0, 6)), `is`(true))
        assertThat(range.extendsToRight(Day5.Range(0, 8)), `is`(false))
    }

    // see https://old.reddit.com/r/adventofcode/comments/1pf0g8l/2025_day_5_part_2_request_for_additional_sample
    @Test
    fun testExtraInput() {
        val input = listOf(
            "200-300",
            "100-101",
            "1-1",
            "2-2",
            "3-3",
            "1-3",
            "1-3",
            "2-2",
            "50-70",
            "10-10",
            "98-99",
            "99-99",
            "99-99",
            "99-100",
            "1-1",
            "2-1",
            "100-100",
            "100-100",
            "100-101",
            "200-300",
            "201-300",
            "202-300",
            "250-251",
            "98-99",
            "100-100",
            "100-101",
            "1-101",
        )
        assertThat(day.doPartTwo(input), `is`(202L))
    }
}
