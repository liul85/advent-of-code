package aoc;

import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;

/** Runs a day's parts against real input and prints timings. */
public final class DayRunner {

    private static final String BOLD = "\u001b[1m";
    private static final String RESET = "\u001b[0m";

    private DayRunner() {}

    public static void run(DaySolution solution) {
        Day day = Day.of(solution.day());
        String input = InputFiles.read("inputs", day);
        System.out.println("----------");
        System.out.println("| Day " + day + " |");
        System.out.println("----------");
        runPart(solution::partOne, input, 1);
        if (day.hasPartTwo()) {
            runPart(solution::partTwo, input, 2);
        }
        System.out.println();
    }

    private static void runPart(Function<String, Optional<?>> part, String input, int partNumber) {
        long start = System.nanoTime();
        Optional<?> result;
        try {
            result = part.apply(input);
        } catch (RuntimeException e) {
            throw new SolutionException(partNumber, e);
        }
        long elapsedNs = System.nanoTime() - start;
        String label = "Part " + partNumber;
        if (result.isPresent()) {
            System.out.println(
                    label + ": " + BOLD + result.get() + RESET + " (" + format(elapsedNs) + ")");
        } else {
            System.out.println(label + ": ✖ (" + format(elapsedNs) + ")");
        }
    }

    public static String format(long nanos) {
        if (nanos < 1_000) {
            return nanos + "ns";
        }
        if (nanos < 1_000_000) {
            return String.format(Locale.ROOT, "%.1fµs", nanos / 1_000.0);
        }
        if (nanos < 1_000_000_000) {
            return String.format(Locale.ROOT, "%.1fms", nanos / 1_000_000.0);
        }
        return String.format(Locale.ROOT, "%.2fs", nanos / 1_000_000_000.0);
    }

    /** Wraps an exception thrown while executing a puzzle solution. */
    public static final class SolutionException extends RuntimeException {

        private final int partNumber;

        SolutionException(int partNumber, Throwable cause) {
            super("Part " + partNumber + " threw an exception", cause);
            this.partNumber = partNumber;
        }

        public int partNumber() {
            return partNumber;
        }
    }
}
