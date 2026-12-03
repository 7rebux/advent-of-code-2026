#!/usr/bin/env kotlin

import java.io.File

data class Point(val x: Int, val y: Int)

val input = File("../input/03.in").readLines()

val width = input[0].length
val height = input.size

val trees = input.flatMapIndexed { y, line ->
  line.mapIndexedNotNull { x, c ->
    if (c == '#') Point(x, y) else null
  }
}.toSet()

val partOne = trees.sumOf { (x, y) ->
  val maxSize = minOf(width - x, height - y)
  (1..<maxSize).count { size ->
    trees.containsAll(listOf(
      Point(x + size, y),
      Point(x, y + size),
      Point(x + size, y + size),
    ))
  }
}

val partTwo = trees.sumOf { a ->
  trees.minus(a).count { c ->
    val dx = c.x - a.x
    val dy = c.y - a.y

    trees.containsAll(listOf(
      Point(c.x - dy, c.y + dx),
      Point(a.x - dy, a.y + dx)
    ))
  }
}.div(4)

println("Part 1: $partOne")
println("Part 2: $partTwo")
