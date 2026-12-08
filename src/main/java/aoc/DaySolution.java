package aoc;

import java.util.Optional;

/** One day's puzzle solution. */
public interface DaySolution {

    int day();

    Optional<?> partOne(String input);

    default Optional<?> partTwo(String input) {
        return Optional.empty();
    }
}
