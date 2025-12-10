package days

import java.util.UUID
import kotlin.math.absoluteValue
import kotlin.math.pow
import kotlin.math.sqrt

class Day8 : Day(8) {

    override fun partOne(): Any {
        val boxes = inputList.map { line -> line.split(",").map { it.toLong() } }.map { Coord3(it[0], it[1], it[2]) }
        System.err.println(boxes)
        System.err.println(boxes.map { it.distanceFrom(boxes.first()) })

        var circuits = mutableListOf<MutableSet<Coord3>>()

        var currentClosest = 0.0
        // set 1000 to 10 when running tests
        (1..10).forEach { _ ->
            val closest = boxes.flatMap { b1 -> boxes.map { b2 -> Triple(b1, b2, b1.distanceFrom(b2)) } }
                .filter { it.third > currentClosest }
                .minBy { it.third }
            //System.err.println("==> $closest")
            currentClosest = closest.third

            val existingCircuits = circuits.filter { it.contains(closest.first) || it.contains(closest.second) }
            if (existingCircuits.isEmpty()) {
                circuits.add(mutableSetOf(closest.first, closest.second))
            } else if (existingCircuits.size == 1) {
                existingCircuits.first() += closest.first
                existingCircuits.first() += closest.second
            } else {
                val combined = existingCircuits.flatten().toMutableSet()
                circuits = circuits.filter { it !in existingCircuits }.toMutableList()
                circuits.add(combined)
            }

            //val existingCircuit = circuits.find { it.contains(closest.first) || it.contains(closest.second) }
            //if (existingCircuit != null) {
            //    existingCircuit += closest.first
            //    existingCircuit += closest.second
            //} else {
            //    circuits.add(mutableSetOf(closest.first, closest.second))
            //}
        }
        circuits.forEach { System.err.println(it) }
        return circuits.sortedBy { it.size }.takeLast(3).fold(1) { acc, set -> acc * set.size }
    }

    // todo this takes over 5 minutes
    override fun partTwo(): Any {
        val boxes = inputList.map { line -> line.split(",").map { it.toLong() } }.map { Coord3(it[0], it[1], it[2]) }
        System.err.println(boxes)
        System.err.println(boxes.map { it.distanceFrom(boxes.first()) })

        var circuits = mutableListOf<MutableSet<Coord3>>()

        var currentClosest = Triple(boxes.first(), boxes.first(), 0.0)
        while (circuits.find { it.size == boxes.size } == null) {
            val closest = boxes.flatMap { b1 -> boxes.map { b2 -> Triple(b1, b2, b1.distanceFrom(b2)) } }
                .filter { it.third > currentClosest.third }
                .minBy { it.third }
            //System.err.println("==> $closest")
            currentClosest = closest

            val existingCircuits = circuits.filter { it.contains(closest.first) || it.contains(closest.second) }
            if (existingCircuits.isEmpty()) {
                circuits.add(mutableSetOf(closest.first, closest.second))
            } else if (existingCircuits.size == 1) {
                existingCircuits.first() += closest.first
                existingCircuits.first() += closest.second
            } else {
                val combined = existingCircuits.flatten().toMutableSet()
                circuits = circuits.filter { it !in existingCircuits }.toMutableList()
                circuits.add(combined)
            }

            //val existingCircuit = circuits.find { it.contains(closest.first) || it.contains(closest.second) }
            //if (existingCircuit != null) {
            //    existingCircuit += closest.first
            //    existingCircuit += closest.second
            //} else {
            //    circuits.add(mutableSetOf(closest.first, closest.second))
            //}
        }
        circuits.forEach { System.err.println(it) }
        return currentClosest.first.x * currentClosest.second.x
    }
}

data class Coord3(val x: Long, val y: Long, val z: Long) {

    var id = BOX_ID++

    // see https://en.wikipedia.org/wiki/Euclidean_distance#Higher_dimensions
    fun distanceFrom(other: Coord3): Double {
        return sqrt(
            (x - other.x).toDouble().pow(2) + (y - other.y).toDouble().pow(2) + (z - other.z).toDouble().pow(2)
        )
    }

    override fun toString(): String {
        return "Box(id=$id, x=$x, y=$y, z=$z)"
        //return "Box(id=$id)"
    }

    companion object {

        private var BOX_ID = 0
    }
}
