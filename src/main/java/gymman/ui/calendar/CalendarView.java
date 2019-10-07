package gymman.ui.calendar;

import java.util.List;

import javafx.scene.layout.Pane;

public interface CalendarView {
    Pane getView();
    void setEntries(List<CalendarEntry> entries);
    void refresh();
}