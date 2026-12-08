package aoc.cli;

import aoc.AocCli;
import aoc.Config;
import aoc.Day;
import aoc.DayRegistry;
import aoc.DayRunner;
import aoc.DaySolution;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;

public final class Commands {

    private static final ZoneOffset AOC_TZ = ZoneOffset.ofHours(-5);

    private Commands() {}

    public static void solve(Day day) {
        DaySolution solution =
                DayRegistry.find(day)
                        .orElseThrow(
                                () ->
                                        new IllegalStateException(
                                                "no solution registered for day "
                                                        + day
                                                        + "; run `./gradlew scaffold -Pday="
                                                        + day.asInt()
                                                        + "` first"));
        DayRunner.run(solution);
    }

    public static void all() {
        List<DaySolution> days = DayRegistry.all();
        if (days.isEmpty()) {
            System.out.println("No days registered yet. Scaffold a day first.");
            return;
        }
        long totalStart = System.nanoTime();
        for (DaySolution solution : days) {
            DayRunner.run(solution);
        }
        long elapsed = System.nanoTime() - totalStart;
        System.out.printf("Total wall time: %.2fms%n", elapsed / 1_000_000.0);
    }

    public static void download(Day day) {
        AocCli.download(day);
    }

    public static void read(Day day) {
        AocCli.read(day);
    }

    public static void today() {
        Day day =
                currentAocDay()
                        .orElseThrow(
                                () ->
                                        new IllegalStateException(
                                                "`today` can only be run between Dec 1 and Dec "
                                                        + Config.lastDay()
                                                        + " (AoC timezone UTC-5). Use scaffold with a specific day."));
        Scaffold.handle(day, true, false);
        AocCli.read(day);
    }

    private static Optional<Day> currentAocDay() {
        ZonedDateTime now = ZonedDateTime.now(AOC_TZ);
        if (now.getMonthValue() != 12) {
            return Optional.empty();
        }
        int dayOfMonth = now.getDayOfMonth();
        try {
            return Optional.of(Day.of(dayOfMonth));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }
}
