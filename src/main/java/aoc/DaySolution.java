package aoc;

import java.util.OptionalLong;

/** One day's puzzle solution. */
public interface DaySolution {

    int day();

    OptionalLong partOne(String input);

    OptionalLong partTwo(String input);
}
