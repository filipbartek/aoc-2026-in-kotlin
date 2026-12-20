fun main() {
    fun solve(barcode: String) = (1..barcode.length).first { instructions ->
        (0..instructions).all { offset ->
            (offset..<barcode.length step instructions).asSequence()
                .map { barcode[it] }
                .filter { it != '?' }
                .zipWithNext()
                .all { (a, b) -> a == b }
        }
    }

    fun part1(input: List<String>): Int {
        return input.sumOf(::solve)
    }

    fun part2(input: List<String>): Int {
        return solve(input.joinToString(""))
    }

    check(part1(readInput("Day04_part1_test")) == 16)
    check(part2(readInput("Day04_part2_test")) == 16)

    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}
