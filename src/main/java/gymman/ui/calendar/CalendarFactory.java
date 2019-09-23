package gymman.ui.calendar;

import java.util.List;

public class CalendarFactory {
    private CalendarFactory() {}

    public static CalendarView week(List<CalendarEntry> entries) {
        return new WeekView().withEntries(entries);
    }
}