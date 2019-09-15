package gymman.ui.selectable_list;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class SelectableList<T> extends AnchorPane {

    @FXML private VBox lstSelected;
    @FXML private VBox lstAvailable;

    private List<T> items = new ArrayList<T>();
    private List<T> selected = new ArrayList<T>();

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

    public void setItems(final List<T> items) {
        this.items.clear();
        this.items.addAll(items);
        this.update();
    }

    public void setSelected(final List<T> items) {
        this.selected.clear();
        this.selected.addAll(items);
        this.update();
    }

    public List<T> getSelectedItems() {
        return new ArrayList<>(this.selected);
    }

    public void clear() {
        this.items.clear();
        this.selected.clear();
        this.update();
    }

    private void update() {
        this.lstAvailable.getChildren().setAll(
            this.buildItems(this.items, ListItem.State.DESELECTED)
        );

        this.lstSelected.getChildren().setAll(
            this.buildItems(this.selected, ListItem.State.SELECTED)
        );
    }

    private void selectItem(final ListItem<T> item) {
        this.items.remove(item.getItem());
        this.selected.add(item.getItem());
        this.update();
    }

    private void removeItem(final ListItem<T> item) {
        this.selected.remove(item.getItem());
        this.items.add(item.getItem());
        this.update();
    }

    private List<ListItem<T>> buildItems(final List<T> items, final ListItem.State state) {
        return items.stream()
            .map(e -> new ListItem<>(e, state))
            .map(i -> {
                i.onSelect(this::selectItem);
                i.onRemove(this::removeItem);
                return i;
            })
            .collect(Collectors.toList());
    }
}
