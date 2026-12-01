#!/usr/bin/env kotlin

import java.io.File

val input = File("../input/01.in").readLines()
val sortedAsc = input
    .map(String::toInt)
    .groupingBy { it }
    .eachCount()
    .entries
    .sortedBy{ it.value }
    .map { it.key }

println("Part 1: ${sortedAsc.takeLast(3).reduce(Int::times)}")
println("Part 2: ${sortedAsc.take(3).reduce(Int::times)}")
