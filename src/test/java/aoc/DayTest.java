package aoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DayTest {

    @Test
    void padsDayNumbers() {
        assertEquals("01", Day.of(1).padded());
        assertEquals("12", Day.of(12).padded());
        assertEquals("Day08", Day.of(8).className());
    }

    @Test
    void rejectsOutOfRangeDays() {
        assertThrows(IllegalArgumentException.class, () -> Day.of(0));
        assertThrows(IllegalArgumentException.class, () -> Day.of(Config.lastDay() + 1));
    }

    @Test
    void parsesValidAndRejectsInvalidDays() {
        assertEquals(Day.of(5), Day.parse(" 05 "));
        assertThrows(IllegalArgumentException.class, () -> Day.parse("abc"));
        assertThrows(IllegalArgumentException.class, () -> Day.parse("0"));
    }

    @Test
    void lastDayHasNoPartTwo() {
        assertTrue(Day.of(1).hasPartTwo());
        assertFalse(Day.of(Config.lastDay()).hasPartTwo());
    }
}
