package fr.aventsportif;

import java.time.LocalDate;
import java.time.Month;

final class CalendarDay {
    enum Period { BEFORE, OPEN, AFTER }

    static Period period(LocalDate date) {
        if (date.getMonth() != Month.DECEMBER) {
            return Period.BEFORE;
        }
        return date.getDayOfMonth() <= 24 ? Period.OPEN : Period.AFTER;
    }

    private CalendarDay() {}
}
