package days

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

    override fun partTwo(): Any {

        val pointsReached = mutableMapOf<Pair<Int, Int>, List<Pair<Int, Int>>>()
//        var tachyonIndices = setOf(inputList.first().indexOf('S'))
        var count = 0
        var tachyonIndicesList = mutableListOf(inputList.first().indexOf('S'))
//        var timelines = 0
//        var diffs = 0
        for (row in inputList.indices) {
            if (row == inputList.lastIndex) break

            //val ends = pointsReached.values.
            System.err.println(row)

            //val newIndices = mutableListOf<Int>()
            //for (index in tachyonIndicesList) {
            //    if (inputList[row + 1][index] == '.') {
            //        newIndices.add(index)
            //    }
            //    else {
            //        newIndices.add(index - 1)
            //        newIndices.add(index + 1)
            //    }
            //}
            //tachyonIndicesList = newIndices
            //tachyonIndicesList = tachyonIndicesList.flatMap {
            //    if (inputList[row + 1][it] == '.') {
            //        //diffs += 1
            //        listOf(it)
            //    } else {
            //        //diffs += if (tachyonIndicesList.contains(it - 1)) 1 else 0
            //        //diffs += if (tachyonIndicesList.contains(it + 1)) 1 else 0
            //        listOf(it - 1, it + 1)
            //    }
            //}
//            tachyonIndices = tachyonIndices.flatMap {
//                if (inputList[row + 1][it] == '.') listOf(it) else {
//                    timelines += 2
//                    listOf(it - 1, it + 1)
//                }
//            }.toSet()
//            System.err.println("${tachyonIndicesList.size} ==> ${tachyonIndices.size}")

        }
        //System.err.println(diffs)

        var tachyonIndices = setOf(inputList.first().indexOf('S') to 1)
        var pathEnds = setOf(inputList.first().indexOf('S') to 1)
        for (row in inputList.indices) {
            if (row == inputList.lastIndex) break
            tachyonIndices = tachyonIndices.flatMap { (index, count) ->
                if (inputList[row + 1][index] == '.') listOf(index to count) else {
                    listOf(index - 1 to count, index + 1 to count)
                }
            }.toSet()
        }
        System.err.println(tachyonIndices)

        inputList.indices.fold(setOf(inputList.first().indexOf('S')) to 0L) { (xs, pathCount), y ->
            if (y == inputList.lastIndex) {
                xs to pathCount
            }
            var new = mutableListOf<Int>()
            xs.forEach { x ->
                if (inputList[y][x] == '^') {
                    new.add(x - 1, x + 1)
                }
            }
            val merges = new.size - new.toSet().size


            xs to pathCount + 1
        }

        return tachyonIndicesList.size
    }
}
