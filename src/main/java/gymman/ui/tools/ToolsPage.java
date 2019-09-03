package gymman.ui.tools;

import java.io.IOException;

import gymman.ui.Controller;
import gymman.ui.Page;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

public class ToolsPage implements Page  {
    private FXMLLoader loader;
    public ToolsPage() {
        this.loader = new FXMLLoader(getClass().getResource("Roles.fxml"));
    }

    @Override
    public String getId() {
        return "Tool_Page";
    }

    @Override
    public String getTitle() {
        return "Creazione Attrezzi";
    }

    @Override
    public void setController(Controller controller) {
        this.loader.setController(controller);

    }

    @Override
    public Controller getController() {
        return this.loader.getController();
    }

    @Override
    public Pane getContent() throws IOException {
        return loader.load();

    }

}
