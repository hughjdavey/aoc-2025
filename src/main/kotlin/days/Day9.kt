package days

import xyz.hughjd.aocutils.Coords.Coord
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

class Day9 : Day(9) {

    private val redTiles = inputList.map { it.split(",").map { it.toInt() } }.map { Coord(it[0], it[1]) }

    override fun partOne(): Any {
        //val redTiles = inputList.flatMapIndexed { y, row -> row.mapIndexedNotNull { x, _ -> Coords.Coord(x, y)} }
        //System.err.println(redTiles)
        val manhattans = redTiles.flatMap { tile1 -> redTiles.map { tile2 ->
            Triple(tile1, tile2, tile1.manhattan(tile2))
        } }
        //manhattans.sortedBy { it.third }.reversed().forEach { System.err.println(it) }
        val twoTiles = manhattans.maxBy { it.third }
        return rectArea(twoTiles.first, twoTiles.second)
    }

    override fun partTwo(): Any {
        val greenTiles = (redTiles + redTiles.first()).windowed(2).fold(listOf<Coord>()) { tiles, (r1, r2) ->
            if (r1.y == r2.y) {
                val (min, max) = min(r1.x, r2.x) to max(r1.x, r2.x)
                tiles + (min + 1 ..< max).map { Coord(it, r1.y) }
            } else {
                val (min, max) = min(r1.y, r2.y) to max(r1.y, r2.y)
                tiles + (min + 1 ..< max).map { Coord(r1.x, it) }
            }
        }
        //System.err.println(redTiles)
        //System.err.println(greenTiles)
        //prettyPrint(redTiles, greenTiles)

        val manhattans = redTiles.flatMap { tile1 -> redTiles.map { tile2 ->
            Triple(tile1, tile2, tile1.manhattan(tile2))
        } }
        val manhattansSize = manhattans.size
        System.err.println("manhattans count = ${manhattansSize}")
        var count = 0

        val mfil = manhattans.filter { (c1, c2, d) -> c1.x != c2.x && c1.y != c2.y && d > 100000 }
        System.err.println("mfil count = ${mfil.size}")
        val mfilSize = mfil.size

        /*val manhattans = redTiles.flatMap { tile1 -> redTiles.map { tile2 ->
            Triple(tile1, tile2, tile1.manhattan(tile2))
        } }*/val manhattansFiltered = manhattans.filter { (c1, c2, _) ->
            System.err.println("==> filtering ${count++} of $manhattansSize")
            System.err.println("====> $c1, $c2")
            if (c1.x == c2.x || c1.y == c2.y) {
                false
            } else {
                //System.err.println(System.currentTimeMillis())
                val coords = listOf(c1, c2)

                //System.err.println("$c1, $c2, $d")
                //System.err.println("DIFF = $diff")

                // make list of each coord in full rect
                val xs = coords.minOf { it.x }..coords.maxOf { it.x }
                val ys = coords.minOf { it.y }..coords.maxOf { it.y }
                val t = xs.map { x -> Coord(x, ys.first) }
                val b = xs.map { x -> Coord(x, ys.last) }
                val l = ys.map { y -> Coord(xs.first, y) }
                val r = ys.map { y -> Coord(xs.last, y) }
                //System.err.println("  t = $t")
                //System.err.println("  b = $b")
                val fullRect = (t + r + b + l).toSet()
                System.err.println(fullRect.size)

                // check if each coord is either on a green or red tile OR within shape formed by them
                fullRect.all { it in greenTiles || it in redTiles || it.isBoundedBy2(redTiles + greenTiles) }
            }
        }
        //manhattans.sortedBy { it.third }.reversed().forEach { System.err.println("$it ==> ${rectArea(it.first, it.second)}") }
        //manhattans.sortedBy { it.third }.reversed().forEach { System.err.println("$it ==> ${rectArea(it.first, it.second)}") }
        val twoTiles = manhattansFiltered.maxBy { it.third }
        return rectArea(twoTiles.first, twoTiles.second)
    }

    fun rectArea(c1: Coord, c2: Coord) = c1.diff(c2).let { (abs(it.x) + 1).toLong() * (abs(it.y) + 1) }

    fun prettyPrint(red: List<Coord>, green: List<Coord>) {
        val maxX = max(red.maxOf { it.x }, green.maxOf { it.x }) + 2
        val maxY = max(red.maxOf { it.y }, green.maxOf { it.y }) + 2
        System.err.println(maxX to maxY)
        (0..maxY).forEach { y -> (0..maxX).forEach { x ->
            if (x == 0) println()
            print(if (Coord(x, y) in red) '#' else if (Coord(x, y) in green) 'X' else '.')
        } }
    }
}

private fun Coord.isBoundedBy(coords: List<Coord>): Boolean {
    val searchLimit = 1000
    val a = (0..searchLimit).fold(listOf(this)) { acc, _ -> acc + acc.last().plusX(1) }
    val b = (0..searchLimit).fold(listOf(this)) { acc, _ -> acc + acc.last().minusX(1) }
    val c = (0..searchLimit).fold(listOf(this)) { acc, _ -> acc + acc.last().plusY(1) }
    val d = (0..searchLimit).fold(listOf(this)) { acc, _ -> acc + acc.last().minusY(1) }
    return a.any { it in coords } && b.any { it in coords } && c.any { it in coords } && d.any { it in coords }
}

// ... existing code ...
private fun Coord.isBoundedBy2(coords: List<Coord>): Boolean {
    val searchLimit = 1000
    var hasPosX = false
    var hasNegX = false
    var hasPosY = false
    var hasNegY = false

    for (c in coords) {
        // Check horizontal alignment
        if (c.y == this.y) {
            val diff = c.x - this.x
            if (diff in 0..searchLimit) hasPosX = true
            else if (diff >= -searchLimit && diff <= 0) hasNegX = true
        }
        // Check vertical alignment
        if (c.x == this.x) {
            val diff = c.y - this.y
            if (diff in 0..searchLimit) hasPosY = true
            else if (diff >= -searchLimit && diff <= 0) hasNegY = true
        }

        // Optimization: Return early if all directions are bounded
        if (hasPosX && hasNegX && hasPosY && hasNegY) return true
    }
    return false
}
