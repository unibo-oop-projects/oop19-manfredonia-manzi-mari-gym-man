package gymman.ui.calendar;

import java.time.LocalDate;
import java.time.LocalTime;

import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import lombok.Builder;
import lombok.Getter;

@Builder
public class CalendarEntry extends Pane {
    @Getter private LocalDate date;
    @Getter private LocalTime time;
    @Getter private String text;

    public Pane getView() {
        VBox container = new VBox();
        container.getChildren().add(new Label(this.text));
        return container;
    }
}