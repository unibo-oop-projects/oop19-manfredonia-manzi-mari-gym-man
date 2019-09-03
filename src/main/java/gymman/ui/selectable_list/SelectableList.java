package gymman.ui.selectable_list;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class SelectableList<T> extends AnchorPane {

    @FXML private VBox lstSelected;
    @FXML private VBox lstAvailable;

    public SelectableList() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("SelectableList.fxml"));
        loader.setRoot(this);
        loader.setController(this);

        try {
            loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void setItems(List<T> items) {
        this.lstAvailable.getChildren().addAll(this.buildItems(items, ListItem.State.DESELECTED));
    }

    public void setSelected(List<T> items) {
        this.lstAvailable.getChildren().addAll(this.buildItems(items, ListItem.State.SELECTED));
    }

    public List<T> getSelectedItems() {
        return this.lstSelected.getChildren().stream()
            .map(e -> ((ListItem<T>)e).getItem()) // the cast is pretty safe, as we only fill the list with ListItem-s
            .collect(Collectors.toList());
    }

    public void clear() {
        this.lstAvailable.getChildren().clear();
        this.lstSelected.getChildren().clear();
    }

    private List<ListItem<T>> buildItems(List<T> items, ListItem.State state) {
        return items.stream()
            .map(e -> {
                ListItem<T> item = new ListItem<>(e, state);
                item.onSelect(i -> {
                    this.lstAvailable.getChildren().remove(i);
                    this.lstSelected.getChildren().add(i);
                });
                item.onRemove(i -> {
                    this.lstSelected.getChildren().remove(i);
                    this.lstAvailable.getChildren().add(i);
                });
                return item;
            })
            .collect(Collectors.toList());
    }
}