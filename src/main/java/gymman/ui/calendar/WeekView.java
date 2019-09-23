package gymman.ui.calendar;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public final class WeekView extends GridPane implements CalendarView {

    @FXML
    private GridPane calendar;
    @FXML
    private ColumnConstraints colTimes;

    private FXMLLoader loader;
    private DateTimeFormatter timeFormatter = DateTimeFormatter.ISO_TIME;
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_DATE;

    private LocalDate date;
    private List<CalendarEntry> entries = new ArrayList<>();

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
    public CalendarView withEntries(List<CalendarEntry> entries) {
        // TODO
        return this;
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
        List<VBox> timeCells = IntStream.range(0, 24).mapToObj(i -> LocalTime.of(i, 0))
                .map(e -> this.buildTimeCell(e)).collect(Collectors.toList());

        int idx = 0;
        for (VBox cell : timeCells) {
            this.calendar.add(cell, 0, idx);
            idx += 1;
        }

        List<VBox> dateCells = IntStream.range(0, 6).mapToObj(i -> this.date.plusDays(i))
                .map(e -> this.buildDateCell(e)).collect(Collectors.toList());

        idx = 0;
        for (VBox cell : dateCells) {
            this.calendar.add(cell, idx, 0);
            idx += 1;
        }
    }

    private VBox buildTimeCell(LocalTime time) {
        VBox cell = new VBox();
        cell.getChildren().add(new Label(time.format(this.timeFormatter)));
        return cell;
    }

    private VBox buildDateCell(LocalDate date) {
        VBox cell = new VBox();
        cell.getChildren().add(new Label(date.format(this.dateFormatter)));
        return cell;
    }

    @Override
    public CalendarView withStartDate(LocalDate date) {
        // TODO Auto-generated method stub
        return null;
    }

    
}