package aoc;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Thin wrapper around the external {@code aoc-cli} binary. */
public final class AocCli {

    private AocCli() {}

    public static void requireInstalled() {
        try {
            Process process = new ProcessBuilder("aoc", "-V")
                    .redirectOutput(ProcessBuilder.Redirect.DISCARD)
                    .redirectError(ProcessBuilder.Redirect.DISCARD)
                    .start();
            int code = process.waitFor();
            if (code != 0) {
                throw new IllegalStateException("aoc-cli exited with status " + code);
            }
        } catch (IOException e) {
            throw new IllegalStateException(
                    "command \"aoc\" not found. Install with: cargo install aoc-cli --version 0.12.0",
                    e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("interrupted while checking aoc-cli", e);
        }
    }

    public static void download(Day day) {
        requireInstalled();
        Path input = InputFiles.path("inputs", day.padded() + ".txt");
        Path puzzle = InputFiles.path("puzzles", day.padded() + ".md");
        List<String> args = baseArgs(day);
        args.addAll(
                List.of(
                        "--overwrite",
                        "--input-file",
                        input.toString(),
                        "--puzzle-file",
                        puzzle.toString(),
                        "download"));
        run(args);
        System.out.println("---");
        System.out.println("🎄 Successfully wrote input to \"" + input + "\".");
        System.out.println("🎄 Successfully wrote puzzle to \"" + puzzle + "\".");
    }

    public static void read(Day day) {
        requireInstalled();
        Path puzzle = InputFiles.path("puzzles", day.padded() + ".md");
        List<String> args = baseArgs(day);
        args.addAll(List.of("--description-only", "--puzzle-file", puzzle.toString(), "read"));
        run(args);
    }

    private static List<String> baseArgs(Day day) {
        List<String> args = new ArrayList<>();
        args.add("--year");
        args.add(Integer.toString(Config.year()));
        args.add("--day");
        args.add(Integer.toString(day.asInt()));
        return args;
    }

    private static void run(List<String> args) {
        List<String> command = new ArrayList<>();
        command.add("aoc");
        command.addAll(args);
        try {
            Process process = new ProcessBuilder(command).inheritIO().start();
            int code = process.waitFor();
            if (code != 0) {
                throw new IllegalStateException("aoc-cli exited with status " + code);
            }
        } catch (IOException e) {
            throw new IllegalStateException("failed to invoke aoc-cli", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("interrupted while running aoc-cli", e);
        }
    }
}
