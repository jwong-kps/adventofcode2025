package aoc2025.day01

import aoc2025.Day
import aoc2025.readInput

class Day01 : Day<Int, Int> {
    override fun part1(input: List<String>): Int = input.sumOf { it.toInt() }

    override fun part2(input: List<String>): Int = input.sumOf { val n = it.toInt(); n * n }
}

fun main() {
    val solver = Day01()
    val input = readInput(day = 1)
    println("Part 1: ${solver.part1(input)}")
    println("Part 2: ${solver.part2(input)}")
}
