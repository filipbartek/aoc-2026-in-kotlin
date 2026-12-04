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

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
