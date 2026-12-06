fun main() {
    fun part1(input: List<String>): Int {
        var acc = 0
        input.withIndex().forEach { (topRowIndex, topRow) ->
            val maxSide = input.size - topRowIndex - 1
            val treePositions = topRow.withIndex().filter { (_, char) -> char == '#' }.map { (position, _) -> position }
            val pairs = treePositions.asSequence().flatMapIndexed { index, left ->
                treePositions.asSequence()
                    .drop(index + 1)
                    .takeWhile { right -> right - left <= maxSide }
                    .map { right -> left to right }
            }
            pairs.forEach { (left, right) ->
                val bottomRow = input[topRowIndex + right - left]
                if (bottomRow[left] == '#' && bottomRow[right] == '#') acc++
            }
        }
        return acc
    }

    fun part2(input: List<String>): Int {
        var acc = 0
        input.indices.forEach { row0 ->
            input[0].indices.forEach { col0 ->
                if (input[row0][col0] != '#') return@forEach
                input.indices.forEach { row1 ->
                    input[0].indices.forEach { col1 ->
                        if (row1 == row0 && col1 == col0) return@forEach
                        if (input[row1][col1] != '#') return@forEach
                        val row10 = row1 - row0
                        val col10 = col1 - col0
                        try {
                            val row2 = row1 + col10
                            val col2 = col1 - row10
                            if (input[row2][col2] != '#') return@forEach
                            val row3 = row0 + col10
                            val col3 = col0 - row10
                            if (input[row3][col3] != '#') return@forEach
                            acc++
                        } catch (e: IndexOutOfBoundsException) {
                        }
                    }
                }
            }
        }
        return acc / 4
    }

    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
