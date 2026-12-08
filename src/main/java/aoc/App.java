package aoc;

import aoc.cli.Commands;
import aoc.cli.Scaffold;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;

/** Advent of Code CLI entrypoint. */
public final class App {

    private App() {}

    public static void main(String[] args) {
        if (args.length == 0) {
            printUsage();
            System.exit(1);
        }
        String command = args[0];
        List<String> rest = new ArrayList<>(List.of(args).subList(1, args.length));
        try {
            switch (command) {
                case "scaffold" -> {
                    Day day = requireDay(rest);
                    boolean download = rest.remove("--download");
                    boolean overwrite = rest.remove("--overwrite");
                    ensureNoExtra(rest);
                    Scaffold.handle(day, download, overwrite);
                }
                case "download" -> {
                    Day day = requireDay(rest);
                    ensureNoExtra(rest);
                    Commands.download(day);
                }
                case "read" -> {
                    Day day = requireDay(rest);
                    ensureNoExtra(rest);
                    Commands.read(day);
                }
                case "solve" -> {
                    Day day = requireDay(rest);
                    ensureNoExtra(rest);
                    Commands.solve(day);
                }
                case "all" -> {
                    ensureNoExtra(rest);
                    Commands.all();
                }
                case "today" -> {
                    ensureNoExtra(rest);
                    Commands.today();
                }
                case "help", "--help", "-h" -> {
                    printUsage();
                    return;
                }
                default -> {
                    System.err.println("Unknown command: " + command);
                    printUsage();
                    System.exit(1);
                }
            }
        } catch (DayRunner.SolutionException e) {
            System.err.println("Error in Part " + e.partNumber() + ":");
            e.getCause().printStackTrace(System.err);
            System.exit(1);
        } catch (IllegalArgumentException | IllegalStateException | UncheckedIOException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }

    private static Day requireDay(List<String> args) {
        if (args.isEmpty() || args.getFirst().startsWith("-")) {
            throw new IllegalArgumentException("missing day argument");
        }
        return Day.parse(args.removeFirst());
    }

    private static void ensureNoExtra(List<String> args) {
        if (!args.isEmpty()) {
            throw new IllegalArgumentException("unexpected argument(s): " + args);
        }
    }

    private static void printUsage() {
        System.out.printf(
                """
                Advent of Code %d CLI

                Commands:
                  scaffold <day> [--download] [--overwrite]
                  download <day>
                  read <day>
                  solve <day>
                  all
                  today

                Gradle shortcuts:
                  ./gradlew scaffold -Pday=1
                  ./gradlew scaffold -Pday=1 -Pdownload
                  ./gradlew download -Pday=1
                  ./gradlew read -Pday=1
                  ./gradlew solve -Pday=1
                  ./gradlew all
                  ./gradlew today
                  ./gradlew test
                """,
                Config.year());
    }
}
