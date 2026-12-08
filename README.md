# Advent of Code 2026

Solutions for [Advent of Code 2026](https://adventofcode.com/2026) in Java 25 (Gradle).

> **Day count:** Advent of Code uses **12 days** for 2025 onward (not 25). This project matches
> [fspoettel/advent-of-code-rust](https://github.com/fspoettel/advent-of-code-rust): valid days are
> `1`–`12`, configured via `aocLastDay` in `gradle.properties`.

## Setup

1. Clone or open this project (`advent-of-code/2026`).
2. Use the Gradle wrapper (`./gradlew`). It provisions a **JDK 25** toolchain automatically via Foojay if needed.
3. (Recommended) Install [`aoc-cli`](https://github.com/scarvalhojr/aoc-cli/) for input download:
   ```sh
   cargo install aoc-cli --version 0.12.0
   ```
4. Put your Advent of Code session cookie in `~/.adventofcode.session`.

## Usage

### Scaffold a day

```sh
./gradlew scaffold -Pday=1
# or also download input + puzzle text:
./gradlew scaffold -Pday=1 -Pdownload
```

Creates:

- `src/main/java/aoc/days/Day01.java`
- `src/test/java/aoc/days/Day01Test.java`
- empty `data/examples/01.txt` and `data/inputs/01.txt`
- a registration line in `DayRegistry`

### Download / read

```sh
./gradlew download -Pday=1
./gradlew read -Pday=1
```

Inputs and puzzle markdown live under `data/` and are gitignored (examples are committed).

### Solve

```sh
./gradlew solve -Pday=1
./gradlew all
```

### Today (during December)

```sh
./gradlew today
```

Scaffolds the current AoC day (UTC−5), downloads input, and prints the description.

### Tests

Fill `data/examples/NN.txt`, then:

```sh
./gradlew test
./gradlew test --tests aoc.days.Day01Test
```

## Layout

```text
data/inputs/     # personal inputs (gitignored)
data/examples/   # sample inputs (committed)
data/puzzles/    # puzzle markdown (gitignored)
src/main/java/aoc/days/   # DayNN solutions
src/test/java/aoc/days/   # JUnit 5 tests
templates/       # scaffold templates
```

## Notes

- Answers are `Optional<?>` (`partOne` / `partTwo`), so days can return numbers (`Optional.of(42L)`) or strings (`Optional.of("ABCD")`).
- `DayRegistry` is edited by `scaffold` — keep the `// <days>` markers.
- Deferred vs the Rust template: `time` / README benchmarks, `--submit`, and readme-stars automation.
