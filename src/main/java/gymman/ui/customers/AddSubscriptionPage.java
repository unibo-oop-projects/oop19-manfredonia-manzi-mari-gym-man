package gymman.ui.customers;

import java.io.IOException;
import java.util.Optional;

import gymman.ui.Controller;
import gymman.ui.Page;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

public class AddSubscriptionPage implements Page {

    private FXMLLoader loader;
    private Optional<Pane> root = Optional.empty();

    public AddSubscriptionPage() {
        this.loader = new FXMLLoader(getClass().getResource("creazioneAbbonamento.fxml"));
    }

    @Override
    public String getId() {
        return "subscription_creation";
    }

    @Override
    public String getTitle() {
        return "Create subscription";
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
