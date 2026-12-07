package aoc;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Reads puzzle inputs and examples from the {@code data/} directory. */
public final class InputFiles {

    private InputFiles() {}

    public static String read(String folder, int day) {
        return read(folder, Day.of(day));
    }

    public static String read(String folder, Day day) {
        return readPath(path(folder, day.padded() + ".txt"));
    }

    /** Reads a split example file such as {@code 01-2.txt}. */
    public static String readPart(String folder, int day, int part) {
        return readPart(folder, Day.of(day), part);
    }

    public static String readPart(String folder, Day day, int part) {
        return readPath(path(folder, day.padded() + "-" + part + ".txt"));
    }

    public static Path path(String folder, String fileName) {
        return Path.of("data", folder, fileName);
    }

    private static String readPath(Path path) {
        try {
            return Files.readString(path);
        } catch (IOException e) {
            throw new UncheckedIOException("could not open input file: " + path, e);
        }
    }
}
