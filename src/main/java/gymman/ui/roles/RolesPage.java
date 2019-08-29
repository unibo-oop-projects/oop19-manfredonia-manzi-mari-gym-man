package gymman.ui.roles;

import java.io.IOException;
import java.util.Optional;

import gymman.ui.Controller;
import gymman.ui.Page;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

public class RolesPage implements Page {
    private FXMLLoader loader;
    private Optional<Pane> root = Optional.empty();

    public RolesPage() {
        this.loader = new FXMLLoader(getClass().getResource("Roles.fxml"));
    }

    @Override
    public String getId() {
        return "roles_list";
    }

    @Override
    public String getTitle() {
        return "User Roles";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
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
        if (!this.root.isPresent()) {
            this.root = Optional.of(this.loader.load());
        }
        return this.root.get();
    }

}
