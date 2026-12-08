package aoc.cli;

import aoc.AocCli;
import aoc.Day;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Scaffold {

    private static final Path DAY_TEMPLATE = Path.of("templates", "DayNN.java.template");
    private static final Path TEST_TEMPLATE = Path.of("templates", "DayNNTest.java.template");
    private static final Path REGISTRY = Path.of("src", "main", "java", "aoc", "DayRegistry.java");
    private static final Pattern DAYS_BLOCK =
            Pattern.compile("(?s)(// <days>\\R)(.*?)([ \\t]*// </days>)");

    private Scaffold() {}

    public static void handle(Day day, boolean download, boolean overwrite) {
        writeSolution(day, overwrite);
        writeTest(day, overwrite);
        Path inputFile = Path.of("data", "inputs", day.padded() + ".txt");
        if (touch(inputFile)) {
            System.out.println("Created empty input file \"" + inputFile + "\"");
        } else {
            System.out.println("Kept existing input file \"" + inputFile + "\"");
        }
        Path exampleFile = Path.of("data", "examples", day.padded() + ".txt");
        if (touch(exampleFile)) {
            System.out.println("Created empty example file \"" + exampleFile + "\"");
        } else {
            System.out.println("Kept existing example file \"" + exampleFile + "\"");
        }
        register(day);
        System.out.println("---");
        System.out.println(
                "🎄 Type `./gradlew solve -Pday=" + day.asInt() + "` to run your solution.");
        if (download) {
            AocCli.download(day);
        }
    }

    private static void writeSolution(Day day, boolean overwrite) {
        Path target = Path.of("src", "main", "java", "aoc", "days", day.className() + ".java");
        write(target, render(read(DAY_TEMPLATE), day), overwrite);
        System.out.println("Created module file \"" + target + "\"");
    }

    private static void writeTest(Day day, boolean overwrite) {
        Path target = Path.of("src", "test", "java", "aoc", "days", day.className() + "Test.java");
        String template = renderTest(read(TEST_TEMPLATE), day);
        write(target, template, overwrite);
        System.out.println("Created test file \"" + target + "\"");
    }

    static String renderTest(String template, Day day) {
        String rendered = render(template, day);
        if (!day.hasPartTwo()) {
            rendered =
                    rendered.replaceAll(
                            "(?s)\\R\\s*@Test\\R\\s*void partTwoExample\\(\\) \\{.*?\\}\\R", "\n");
        }
        return rendered;
    }

    private static void register(Day day) {
        String source = read(REGISTRY);
        String updated = registerInSource(source, day);
        if (updated.equals(source)) {
            System.out.println("Day " + day + " already registered in DayRegistry.");
            return;
        }
        try {
            Files.writeString(REGISTRY, updated, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        System.out.println("Registered " + day.className() + " in DayRegistry.");
    }

    static String registerInSource(String source, Day day) {
        Matcher matcher = DAYS_BLOCK.matcher(source);
        if (!matcher.find()) {
            throw new IllegalStateException(
                    "DayRegistry.java is missing day registration markers");
        }
        String body = matcher.group(2);
        String line = "        register(days, new aoc.days." + day.className() + "());";
        if (body.contains(line)) {
            return source;
        }
        String updatedBody;
        if (body.isBlank()) {
            updatedBody = line + "\n";
        } else {
            updatedBody = body;
            if (!updatedBody.endsWith("\n")) {
                updatedBody += "\n";
            }
            updatedBody += line + "\n";
        }
        String replacement = matcher.group(1) + updatedBody + matcher.group(3);
        return matcher.replaceFirst(Matcher.quoteReplacement(replacement));
    }

    private static String render(String template, Day day) {
        return template
                .replace("%DAY_INT%", Integer.toString(day.asInt()))
                .replace("%DAY_PADDED%", day.padded())
                .replace("%CLASS%", day.className());
    }

    private static void write(Path path, String contents, boolean overwrite) {
        try {
            if (Files.exists(path) && !overwrite) {
                throw new IllegalStateException(
                        "refusing to overwrite existing file: "
                                + path
                                + " (pass --overwrite / -Poverwrite)");
            }
            Files.createDirectories(path.getParent());
            Files.writeString(
                    path,
                    contents,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING,
                    StandardOpenOption.WRITE);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static boolean touch(Path path) {
        try {
            Files.createDirectories(path.getParent());
            if (!Files.exists(path)) {
                Files.writeString(path, "", StandardCharsets.UTF_8);
                return true;
            }
            return false;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static String read(Path path) {
        try {
            return Files.readString(path);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
