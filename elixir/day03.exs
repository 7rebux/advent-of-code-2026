defmodule Day03 do
  def parse(input), do: input |> String.trim() |> String.split("\n")

  def part1(input), do: input

  def part2(input) do
    input
  end
end

input = File.read!("./input/03.in") |> Day03.parse()

IO.puts("Part 1: #{Day03.part1(input)}")
IO.puts("Part 2: #{Day03.part2(input)}")
