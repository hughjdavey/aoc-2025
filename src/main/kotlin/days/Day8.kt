package days

import kotlin.math.pow
import kotlin.math.sqrt

class Day8 : Day(8) {

    private val boxes = inputList.map { line -> line.split(",").map { it.toLong() } }.map { Coord3(it[0], it[1], it[2]) }

    override fun partOne(): Any {
        var circuits = mutableListOf<MutableSet<Coord3>>()
        var currentClosest = Triple(boxes.first(), boxes.first(), 0.0)
        // set 1000 to 10 when running tests
        (1..1000).forEach { _ ->
            val pair = connect(currentClosest, circuits)
            circuits = pair.first
            currentClosest = pair.second
        }
        return circuits.sortedBy { it.size }.takeLast(3).fold(1) { acc, set -> acc * set.size }
    }

    // todo this takes almost 5 minutes
    override fun partTwo(): Any {
        var circuits = mutableListOf<MutableSet<Coord3>>()
        var currentClosest = Triple(boxes.first(), boxes.first(), 0.0)
        while (circuits.find { it.size == boxes.size } == null) {
            val pair = connect(currentClosest, circuits)
            circuits = pair.first
            currentClosest = pair.second
        }
        return currentClosest.first.x * currentClosest.second.x
    }

    private fun connect(currentClosest: Triple<Coord3, Coord3, Double>, circuits: MutableList<MutableSet<Coord3>>): Pair<MutableList<MutableSet<Coord3>>, Triple<Coord3, Coord3, Double>> {
        var currentClosest1 = currentClosest
        var circuits1 = circuits
        val closest = boxes.flatMap { b1 -> boxes.map { b2 -> Triple(b1, b2, b1.distanceFrom(b2)) } }
            .filter { it.third > currentClosest1.third }
            .minBy { it.third }
        currentClosest1 = closest

        val existingCircuits = circuits1.filter { it.contains(closest.first) || it.contains(closest.second) }
        if (existingCircuits.isEmpty()) {
            circuits1.add(mutableSetOf(closest.first, closest.second))
        } else if (existingCircuits.size == 1) {
            existingCircuits.first() += closest.first
            existingCircuits.first() += closest.second
        } else {
            val combined = existingCircuits.flatten().toMutableSet()
            circuits1 = circuits1.filter { it !in existingCircuits }.toMutableList()
            circuits1.add(combined)
        }
        return Pair(circuits1, currentClosest1)
    }
}

data class Coord3(val x: Long, val y: Long, val z: Long) {

    // see https://en.wikipedia.org/wiki/Euclidean_distance#Higher_dimensions
    fun distanceFrom(other: Coord3): Double {
        return sqrt(
            (x - other.x).toDouble().pow(2) + (y - other.y).toDouble().pow(2) + (z - other.z).toDouble().pow(2)
        )
    }
}
