import io.github.oshai.kotlinlogging.KotlinLogging

private val logger = KotlinLogging.logger {}

fun main() {
    val pattern = "roygbv"
    assert(pattern.length == pattern.toList().distinct().size)

    fun part1(input: List<String>): Int {
        val program = input.single()
        var rotations = 0
        var pos = 0
        program.forEach {
            val nextPos = pattern.indexOf(it)
            if (nextPos <= pos) rotations++
            pos = nextPos
        }
        return rotations * pattern.length + pos
    }

    fun part2(input: List<String>): Int {
        val program = input.single()
        logger.info { pattern.associateWith { it in program } }
        if (program.isEmpty()) return 0
        assert(pattern.toSet().containsAll(program.toSet()))
        val instructions = pattern.drop(1) + pattern.take(1)
        val penalty =
            instructions.length - 1 - instructions.withIndex()
                .first { (_, instruction) -> instruction in program }.index
        return program.length * 6 - penalty
    }

    check(part1(listOf("obbvb")) == 16)
    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)

    check(part2(listOf("rybryb")) == 32)
    check(part2(listOf("vrvbvg")) == 33)
    check(part2(listOf("groovyyoyo")) == 55)
    check(part2(listOf("roygbvroygbvroygbv")) == 103)

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
