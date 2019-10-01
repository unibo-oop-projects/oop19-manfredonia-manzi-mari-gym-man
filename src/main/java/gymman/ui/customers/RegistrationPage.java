package gymman.ui.customers;

import java.io.IOException;
import java.util.Optional;

import gymman.ui.Controller;
import gymman.ui.Page;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

public class RegistrationPage implements Page {

    private FXMLLoader loader;
    private Optional<Pane> root = Optional.empty();

    public RegistrationPage() {
        this.loader = new FXMLLoader(getClass().getResource("elencoIscrizioni.fxml"));
    }

    @Override
    public String getId() {
        return "registrations_list";
    }

    @Override
    public String getTitle() {
        return "Registrations list";
    }

    @Override
    public boolean hasMenuEntry() {
        return false;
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
