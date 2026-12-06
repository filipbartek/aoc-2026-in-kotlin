fun main() {
    fun List<String>.counts() = this
        .asSequence()
        .map { it.toInt() }
        .groupingBy { it }
        .eachCount()
        .asSequence()

    fun part1(input: List<String>): Int {
        return input
            .counts()
            .sortedByDescending { (_, count) -> count }
            .take(3)
            .map { (id, _) -> id }
            .reduce { total, next -> total * next }
    }

    fun part2(input: List<String>): Int {
        return input
            .counts()
            .sortedBy { (_, count) -> count }
            .take(3)
            .map { (id, _) -> id }
            .reduce { total, next -> total * next }
    }

    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
