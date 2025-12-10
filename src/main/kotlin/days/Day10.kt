package days

class Day10 : Day(10) {

    override fun partOne(): Any {
        val machines = inputList.map {
            val lights = it.substring(0, it.indexOf("]") + 1)
                .replace(Regex("[\\[\\]]"), "").split("")
                .filter { it.isNotEmpty() }
            val buttons = it.substring(it.indexOf("]") + 2, it.indexOf("{") - 1)
                .replace(Regex("[()]"), "").split(" ")
                .map { it.split(",").map { it.toInt() } }//.split(",").toSet()
            val joltageRequirements = it.substring(it.indexOf("{"))
                .replace(Regex("[{}]"), "").split(",")
                .map { it.toInt() }
            Machine(lights, buttons, joltageRequirements)
        }
        System.err.println(machines)
        return machines.slice(23..25).mapIndexed { i, m ->
            System.err.println("Machine $i of ${machines.size}")
            m.buttons.permutations().map { p ->
                m.copy().toggleUntil(p)
            }.min()
        }.sum()
    }

    // Source - https://stackoverflow.com/a/76639299
    // Posted by Eric-Wubbo Lameijer
    // Retrieved 2025-12-10, License - CC BY-SA 4.0
    private fun <E> List<E>.permutations(builtSequence: List<E> = listOf()): List<List<E>> =
        if (isEmpty()) listOf(builtSequence)
        else flatMap { (this - it).permutations(builtSequence + it) }


    override fun partTwo(): Any {
        return 0
    }

    data class Machine(val startLights: List<String>, val buttons: List<List<Int>>, val joltage: List<Int>) {

        val lights = MutableList(startLights.size) { _ -> "." }

        fun toggle(button: List<Int>) {
            button.withIndex().forEach { lights[it.value] = if (lights[it.value] == ".") "#" else "." }
        }

        fun toggleUntil(buttons: List<List<Int>>): Int {
            var count = 0
            for (button in buttons) {
                count++
                toggle(button)
                if (lights.joinToString("") == startLights.joinToString("")) break
            }
            return count
        }

        override fun toString(): String {
            return "Machine(startLights=$startLights, buttons=$buttons, joltage=$joltage, lights=$lights)"
        }
    }
}
