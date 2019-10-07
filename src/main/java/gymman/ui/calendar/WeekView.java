package gymman.ui.calendar;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public final class WeekView extends AnchorPane implements CalendarView {

    @FXML private GridPane calendar;
    @FXML private ColumnConstraints colTimes;

    private FXMLLoader loader;
    private DateTimeFormatter timeFormatter = DateTimeFormatter.ISO_TIME;
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_DATE;

    private List<CalendarEntry> entries;

    public WeekView() {
        this.loader = new FXMLLoader(getClass().getResource("WeekView.fxml"));
        loader.setRoot(this);
        loader.setController(this);

        try {
            loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void setEntries(List<CalendarEntry> entries) {
        this.entries = entries;
        this.refreshDates();
        this.refresh();
    }

    @Override
    public Pane getView() {
        return this.loader.getRoot();
    }

    @Override
    public void refresh() {
        this.entries.stream()
            .sorted((a, b) -> a.getTime().compareTo(b.getTime()))
            .forEach(e -> this.calendar.add(e.getView(), e.getDate().getDayOfWeek().getValue(), e.getTime().getHour()));
    }

    public void initialize() {
        List<Pane> timeCells = IntStream.range(0, 24).mapToObj(i -> LocalTime.of(i, 0))
            .map(e -> this.buildTimeCell(e)).collect(Collectors.toList());

        int idx = 1;
        for (Pane cell : timeCells) {
            this.calendar.add(cell, 0, idx);
            idx += 1;
        }

        /*for (int x = 1; x <= 7; x++) {
            for (int j = 1; j <= 24; j++) {
                this.calendar.add(this.buildEmptyCell(), x, j);
            }
        }*/
    }

    private void refreshDates() {
        Optional<LocalDate> startDate = this.entries.stream()
            .sorted((a, b) -> a.getDate().compareTo(b.getDate()))
            .map(e -> e.getDate())
            .findFirst();
        
        if (!startDate.isPresent()) {
            return;
        }
        
        List<Pane> dateCells = IntStream.range(0, 6).mapToObj(i -> startDate.get().plusDays(i))
            .map(e -> this.buildDateCell(e)).collect(Collectors.toList());

        int idx = 1;
        for (Pane cell : dateCells) {
            this.calendar.add(cell, idx, 1);
            idx += 1;
        }
    }

    private Pane buildEmptyCell() {
        return new VBox();
    }

    private Pane buildTimeCell(LocalTime time) {
        Pane cell = this.buildEmptyCell();
        cell.getChildren().add(new Label(time.format(this.timeFormatter)));
        return cell;
    }

    private Pane buildDateCell(LocalDate date) {
        Pane cell = this.buildEmptyCell();
        cell.getChildren().add(new Label(date.format(this.dateFormatter)));
        return cell;
    }
}
