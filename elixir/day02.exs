defmodule Day02 do
  @pattern "roygbv"
           |> String.graphemes()
           |> Enum.with_index()
           |> Map.new()

  def parse(input), do: input |> String.trim() |> String.graphemes()

  def part1(input), do: travel(input)

  def part2(input) do
    input
    |> Enum.sort_by(&dist(0, @pattern[&1]), :desc)
    |> travel()
  end

  defp travel(instructions) do
    Enum.reduce(instructions, 0, fn c, pos ->
      from = rem(pos, map_size(@pattern))
      dist = dist(from, @pattern[c])

      pos + dist
    end)
  end

  defp dist(from, to) do
    Integer.mod(to - from - 1, map_size(@pattern)) + 1
  end
end

input = File.read!("./input/02.in") |> Day02.parse()

IO.puts("Part 1: #{Day02.part1(input)}")
IO.puts("Part 2: #{Day02.part2(input)}")
