package aoc;

/** Runtime configuration for the Advent of Code year and day range. */
public final class Config {

    private Config() {}

    public static int year() {
        return Integer.parseInt(System.getProperty("aoc.year", "2026"));
    }

    /**
     * Last puzzle day for the configured year. Advent of Code uses 12 days for
     * 2025+, matching fspoettel/advent-of-code-rust.
     */
    public static int lastDay() {
        String override = System.getProperty("aoc.lastDay");
        if (override != null && !override.isBlank()) {
            return Integer.parseInt(override);
        }
        return year() >= 2025 ? 12 : 25;
    }
}
