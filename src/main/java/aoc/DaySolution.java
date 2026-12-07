package aoc;

import java.util.Optional;

/** One day's puzzle solution. */
public interface DaySolution {

    int day();

    Optional<Long> partOne(String input);

    Optional<Long> partTwo(String input);
}
