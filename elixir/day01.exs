defmodule Day01 do
  def parse(input) do
    input
    |> String.trim()
    |> String.split("\n")
    |> Enum.map(&String.to_integer/1)
  end

  def part1(input), do: solve(input, :desc)
  def part2(input), do: solve(input, :asc)

  defp solve(input, order) do
    input
    |> Enum.frequencies()
    |> Enum.sort_by(&elem(&1, 1), order)
    |> Enum.take(3)
    |> Enum.map(&elem(&1, 0))
    |> Enum.product()
  end
end

input = File.read!("./input/01.in") |> Day01.parse()

IO.puts("Part 1: #{Day01.part1(input)}")
IO.puts("Part 2: #{Day01.part2(input)}")
