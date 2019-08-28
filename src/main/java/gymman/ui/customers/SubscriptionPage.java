package gymman.ui.customers;

import java.io.IOException;

import gymman.ui.Controller;
import gymman.ui.Page;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

public class SubscriptionPage implements Page {

    private FXMLLoader loader;

    public SubscriptionPage() {
        this.loader = new FXMLLoader(getClass().getResource("elencoAbbonamenti.fxml"));
    }

    @Override
    public String getId() {
        return "registration_list";
    }

    @Override
    public String getTitle() {
        return "Subscription list";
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
        return this.loader.load();
    }

}
