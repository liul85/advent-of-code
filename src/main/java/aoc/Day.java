package aoc;

import java.util.Objects;

/** A validated Advent of Code day number for the configured year. */
public final class Day implements Comparable<Day> {

    private final int value;

    private Day(int value) {
        this.value = value;
    }

    public static Day of(int day) {
        int last = Config.lastDay();
        if (day < 1 || day > last) {
            throw new IllegalArgumentException(
                    "expecting a day number between 1 and " + last + ", got " + day);
        }
        return new Day(day);
    }

    public static Day parse(String raw) {
        Objects.requireNonNull(raw, "day");
        String trimmed = raw.trim();
        int day;
        try {
            day = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("invalid day: " + raw, e);
        }
        return of(day);
    }

    public int asInt() {
        return value;
    }

    /** Two-digit padded form used in filenames, e.g. {@code 01}. */
    public String padded() {
        return String.format("%02d", value);
    }

    public String className() {
        return "Day" + padded();
    }

    public boolean hasPartTwo() {
        return value != Config.lastDay();
    }

    @Override
    public String toString() {
        return padded();
    }

    @Override
    public int compareTo(Day other) {
        return Integer.compare(value, other.value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Day day && value == day.value;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(value);
    }
}
