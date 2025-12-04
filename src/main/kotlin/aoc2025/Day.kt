package aoc2025

import java.io.FileNotFoundException

interface Day<P1, P2> {
    fun part1(input: List<String>): P1
    fun part2(input: List<String>): P2
}

fun readInput(day: Int, variant: String = "input"): List<String> {
    val suffix = if (variant == "input") "" else "_${variant}"
    val fileName = "day%02d%s.txt".format(day, suffix)
    val stream = object {}.javaClass.classLoader.getResourceAsStream(fileName)
        ?: throw FileNotFoundException("Missing resource: $fileName")
    return stream.bufferedReader().readLines()
}
