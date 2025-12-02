class Day01 {
    fun part1(input: List<String>): Int {
        var p = 50
        return input.count { turn ->
            val offset = turn.drop(1).toInt()
            p = (p + (if (turn.first() == 'L') -offset else offset)).mod(100)
            p == 0
        }
    }


    fun part2(input: List<String>): Int {
        var p = 50
        return input.sumOf { turn ->
            val dist = turn.drop(1).toInt()
            val dir = if (turn.first() == 'R') 1 else -1
            var hits = 0
            repeat(dist) {
                p = (p + dir).mod(100)
                if (p == 0) hits++
            }
            hits
        }
    }
}

fun main() {
    with(Day01()) {
        part1(readInput("Day01")).println()
        part2(readInput("Day01")).println() // 2465, 2670 - too low.
    }
}