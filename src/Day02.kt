class Day02 {

    val List<String>.ranges
        get() = first().split(",").map {
            (it.split("-").let { it[0].toLong()..it[1].toLong() })
        }

    fun part1(input: List<String>): Long =
        input.ranges.sumOf { range ->
            range.sumOf { id ->
                val s = id.toString()
                val isInvalid = s.length.mod(2) == 0
                        && s.chunked(s.length / 2).let { (l, r) -> l == r }
                if (isInvalid) id else 0L
            }
        }

    fun part2(input: List<String>): Long =
        input.ranges.sumOf { range ->
            range.sumOf { id ->
                val s = id.toString()
                val isInvalid = (1..s.length / 2).any { len ->
                    s.length % len == 0 &&
                            s.take(len).repeat(s.length / len) == s
                }
                if (isInvalid) id else 0L
            }
        }
}

fun main() {
    with(Day02()) {
        part1(readInput("Day02")).println() // 26255179562
        part2(readInput("Day02")).println() // 31680313976
    }
}