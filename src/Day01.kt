fun main() {
    fun shortCircuit(input: Collection<List<String>>): Int{
        return input.flatten()
            .distinct()
            .map{ a -> a.toInt() }
            .reduce {a,b  -> a * b }

    }
    fun part1(input: List<String>): Int {
        val values = input.groupBy {it}.values
        if (values.size <= 3) shortCircuit(values)
        
        val sorted = values.sortedWith(compareBy { it.size })
            .asReversed()
            .subList(0, 3)
            .flatten()
            .distinct()
        return sorted.map{ a -> a.toInt() }.reduce {a,b  -> a * b }

    }

    fun part2(input: List<String>): Int {
        val values = input.groupBy {it}.values
        if (values.size <= 3) shortCircuit(values)
    
        val sorted = values.sortedWith(compareBy { it.size })
            .subList(0, 3)
            .flatten()
            .distinct()
        return sorted.map{ a -> a.toInt() }.reduce {a,b  -> a * b }
    }
    
    // Test if implementation meets criteria from the description, like:
    check(part1(listOf("1", "2", "3", "1", "2", "7", "7")) == 14)

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 122120325)

    // // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
