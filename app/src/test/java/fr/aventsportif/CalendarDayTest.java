package fr.aventsportif;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
import java.time.LocalDate;

public class CalendarDayTest {
    @Test public void opensOnlyFromDecemberFirstThroughTwentyFourth() {
        assertEquals(CalendarDay.Period.BEFORE, CalendarDay.period(LocalDate.of(2026, 11, 30)));
        for (int day = 1; day <= 24; day++) {
            assertEquals(CalendarDay.Period.OPEN, CalendarDay.period(LocalDate.of(2026, 12, day)));
        }
        assertEquals(CalendarDay.Period.AFTER, CalendarDay.period(LocalDate.of(2026, 12, 25)));
        assertEquals(CalendarDay.Period.AFTER, CalendarDay.period(LocalDate.of(2026, 12, 31)));
        assertEquals(CalendarDay.Period.BEFORE, CalendarDay.period(LocalDate.of(2027, 1, 1)));
    }
}
