package gymman.ui.selectable_list;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

public class ListItem<T> extends AnchorPane {

    public enum State {
        DESELECTED,
        SELECTED
    }

    public interface SelectHandler<T> {
        void handle(ListItem<T> item);
    }

    @FXML Label label;
    @FXML Pane btnSelect;
    @FXML Pane btnRemove;

    private State state;
    private T item;
    private SelectHandler<T> onSelectHandler;
    private SelectHandler<T> onRemoveHandler;

    public ListItem(T item, State state) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ListItem.fxml"));
        loader.setRoot(this);
        loader.setController(this);

        try {
            loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        this.item = item;
        this.state = state;

        switch (state) {
            case DESELECTED:
                this.remove();
                break;
            case SELECTED:
                this.select();
        }

        this.label.setText(item.toString());
    }

    public State getCurrentState() {
        return this.state;
    }

    public T getItem() {
        return this.item;
    }

    public void select() {
        this.btnRemove.setMouseTransparent(false);
        this.btnSelect.setMouseTransparent(true);
        this.getStyleClass().add("item--selected");
    }

    public void remove() {
        this.btnRemove.setMouseTransparent(true);
        this.btnSelect.setMouseTransparent(false);
        this.getStyleClass().remove("item--selected");
    }

    public void onSelect(SelectHandler<T> handler) {
        this.onSelectHandler = handler;
        
    }

    public void onRemove(SelectHandler<T> handler) {
        this.onRemoveHandler = handler;
        
    }

    @FXML
    private void onItemSelected() {
        this.onSelectHandler.handle(this);
        this.select();
    }

    @FXML
    private void onItemRemoved() {
        this.onRemoveHandler.handle(this);
        this.remove();
    }
}