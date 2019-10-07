package gymman.ui.calendar;

import java.util.List;

public class CalendarFactory {
    private CalendarFactory() {}

    public static CalendarView week(List<CalendarEntry> entries) {
        CalendarView week = new WeekView();
        week.setEntries(entries);
        return week;
    }
}