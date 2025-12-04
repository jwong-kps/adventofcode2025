package aoc2025.day01

import aoc2025.readInput
import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {
    private val solver = Day01()

    @Test
    fun part1_onSampleInput() {
        val input = readInput(day = 1, variant = "sample")
        assertEquals(15, solver.part1(input))
    }

    @Test
    fun part2_onSampleInput() {
        val input = readInput(day = 1, variant = "sample")
        assertEquals(55, solver.part2(input))
    }
}
