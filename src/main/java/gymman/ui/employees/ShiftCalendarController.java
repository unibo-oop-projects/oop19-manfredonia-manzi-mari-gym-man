package gymman.ui.employees;

import java.util.ArrayList;

import gymman.employees.CalendarService;
import gymman.ui.Controller;
import gymman.ui.calendar.CalendarFactory;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;

public class ShiftCalendarController implements Controller {

    private CalendarService calendarService;

    @FXML private BorderPane content;

    public ShiftCalendarController(CalendarService calendarService) {
        this.calendarService = calendarService;
    }

    @Override
    public void onDisplay() {
        this.content.setCenter((Node)CalendarFactory.week(new ArrayList<>()));
    }
    
}
