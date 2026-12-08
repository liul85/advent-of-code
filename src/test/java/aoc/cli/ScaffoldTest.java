package aoc.cli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import aoc.Config;
import aoc.Day;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

class ScaffoldTest {

    private static final String EMPTY_REGISTRY =
            """
                private static Map<Integer, DaySolution> byDay() {
                    Map<Integer, DaySolution> days = new LinkedHashMap<>();
                    // <days>
                    // </days>
                    return days;
                }
            """;

    @Test
    void registersMultipleDaysWithoutExtraBlankLines() {
        String afterDay1 = Scaffold.registerInSource(EMPTY_REGISTRY, Day.of(1));
        assertEquals(
                """
                    private static Map<Integer, DaySolution> byDay() {
                        Map<Integer, DaySolution> days = new LinkedHashMap<>();
                        // <days>
                        register(days, new aoc.days.Day01());
                        // </days>
                        return days;
                    }
                """,
                afterDay1);

        String afterDay2 = Scaffold.registerInSource(afterDay1, Day.of(2));
        assertEquals(
                """
                    private static Map<Integer, DaySolution> byDay() {
                        Map<Integer, DaySolution> days = new LinkedHashMap<>();
                        // <days>
                        register(days, new aoc.days.Day01());
                        register(days, new aoc.days.Day02());
                        // </days>
                        return days;
                    }
                """,
                afterDay2);
    }

    @Test
    void registeringSameDayIsIdempotent() {
        String afterDay1 = Scaffold.registerInSource(EMPTY_REGISTRY, Day.of(1));
        assertEquals(afterDay1, Scaffold.registerInSource(afterDay1, Day.of(1)));
    }

    @Test
    void rejectsMissingMarkers() {
        assertThrows(
                IllegalStateException.class,
                () -> Scaffold.registerInSource("class DayRegistry {}", Day.of(1)));
    }

    @Test
    void renderTestKeepsPartTwoForRegularDay() throws IOException {
        String template = Files.readString(Path.of("templates", "DayNNTest.java.template"));
        String rendered = Scaffold.renderTest(template, Day.of(1));

        assertTrue(rendered.contains("class Day01Test"));
        assertTrue(rendered.contains("void partOneExample()"));
        assertTrue(rendered.contains("void partTwoExample()"));
    }

    @Test
    void renderTestStripsPartTwoForLastDay() throws IOException {
        String template = Files.readString(Path.of("templates", "DayNNTest.java.template"));
        Day lastDay = Day.of(Config.lastDay());
        String rendered = Scaffold.renderTest(template, lastDay);

        assertTrue(rendered.contains("class " + lastDay.className() + "Test"));
        assertTrue(rendered.contains("void partOneExample()"));
        assertFalse(rendered.contains("partTwoExample"));
        assertTrue(rendered.trim().endsWith("}"));
    }
}
