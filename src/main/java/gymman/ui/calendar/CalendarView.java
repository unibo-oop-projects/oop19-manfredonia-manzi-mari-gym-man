package gymman.ui.calendar;

import java.time.LocalDate;
import java.util.List;

import javafx.scene.layout.Pane;

public interface CalendarView {
    Pane getView();
    CalendarView withStartDate(LocalDate date);
    CalendarView withEntries(List<CalendarEntry> entries);
    void refresh();
}