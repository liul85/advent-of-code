package aoc;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Explicit registry of scaffolded day solutions.
 *
 * <p>The {@code scaffold} command inserts registrations between the day markers below.
 * Do not remove those markers.
 */
public final class DayRegistry {

    private DayRegistry() {}

    public static List<DaySolution> all() {
        return List.copyOf(byDay().values());
    }

    public static Optional<DaySolution> find(Day day) {
        return Optional.ofNullable(byDay().get(day.asInt()));
    }

    private static Map<Integer, DaySolution> byDay() {
        Map<Integer, DaySolution> days = new LinkedHashMap<>();
        // <days>
        // </days>
        return days;
    }

    static void register(Map<Integer, DaySolution> days, DaySolution solution) {
        DaySolution previous = days.put(solution.day(), solution);
        if (previous != null) {
            throw new IllegalStateException("duplicate registration for day " + solution.day());
        }
    }
}
