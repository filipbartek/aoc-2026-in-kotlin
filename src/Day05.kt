operator fun Regex.contains(text: CharSequence) = this.matches(text)

fun main() {
    // [9] [*9] [/2] [1->9] [oct] [bksp]
    fun newValuesTest(value: Int) = setOf(
        value * 10 + 9,
        value * 9,
        value / 2,
        value.toString().replace("1", "9").toInt(),
        value.toString(8).toInt(),
        value / 10,
    )

    // [oct] [1->9] [*9] [*5] [/3] [6] [bksp] [9] [0->2]
    fun newValues(value: Int) = setOf(
        value.toString(8).toInt(),
        value.toString().replace("1", "9").toInt(),
        value * 9,
        value * 5,
        value / 3,
        value * 10 + 6,
        value / 10,
        value * 10 + 9,
        value.toString().replace("0", "2").toInt(),
    )

    fun run(
        input: List<String>,
        maxDepth: Int? = null,
        maxValue: Int? = null,
    ): Int {
        val buttons = input.single()
        val advance = when (buttons) {
            "[9] [*9] [/2] [1->9] [oct] [bksp]" -> ::newValuesTest
            "[oct] [1->9] [*9] [*5] [/3] [6] [bksp] [9] [0->2]" -> ::newValues
            else -> error("Unknown buttons")
        }

        val visited = mutableSetOf<Int>()

        fun visit(
            value: Int = 0,
            depth: Int = 0,
        ) {
            if (value in visited) return
            if (maxValue != null && value > maxValue) return
            visited.add(value)
            if (maxDepth != null && depth >= maxDepth) return
            advance(value).forEach { visit(it, depth + 1) }
        }

        visit()
        return visited.sum()
    }

    fun part1(input: List<String>): Int {
        return run(input, maxDepth = 3)
    }

    fun part2(input: List<String>): Int {
        return run(input, maxValue = 9999)
    }

    check(part1(readInput("Day05_test")) == 4268)
    check(part2(readInput("Day05_test")) == 35332647)

    val input = readInput("Day05")
    part1(input).println()
    part2(input).println()
}
