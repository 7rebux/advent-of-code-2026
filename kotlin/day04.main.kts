#!/usr/bin/env kotlin

@file:Suppress("SpellCheckingInspection")

import java.io.File

val input = File("../input/04.in").readLines()

fun findLeastInstructions(barcode: String): Int {
  return (1..<barcode.length).firstOrNull { n ->
    val chunk = CharArray(n) { '?' }
    barcode.withIndex().all { (i, c) ->
      when {
        c == '?' -> true
        chunk[i % n] == '?' -> {
          chunk[i % n] = c
          true
        }
        else -> chunk[i % n] == c
      }
    }
  } ?: barcode.length
}

val partOne = input.sumOf(::findLeastInstructions)
val partTwo = input.joinToString("").let(::findLeastInstructions)

println("Part 1: $partOne")
println("Part 2: $partTwo")
