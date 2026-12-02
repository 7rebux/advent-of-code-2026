#!/usr/bin/env kotlin

@file:Suppress("SpellCheckingInspection")

import java.io.File

val input = File("../input/02.in").readText().trim()
val pattern = "roygbv"

fun travel(instructions: String): Int {
  return instructions.fold(0) { pos, c ->
    val from = pos % pattern.length
    val to = pattern.indexOf(c)
    val dist = (to - from - 1).mod(pattern.length) + 1

    pos + dist
  }
}

val sortedInput = input
  .toList()
  .sortedByDescending { c -> (pattern.indexOf(c) - 1).mod(pattern.length) + 1 }
  .joinToString("")

println("Part 1: ${travel(input)}")
println("Part 2: ${travel(sortedInput)}")
