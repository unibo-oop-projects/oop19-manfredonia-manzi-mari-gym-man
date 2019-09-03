package gymman.ui;

import java.io.IOException;

import javafx.scene.layout.Pane;

public interface Page {
    String getId();
    String getTitle();
    boolean hasMenuEntry();
    void setController(Controller controller);
    Controller getController();
    Pane getContent() throws IOException;
}
