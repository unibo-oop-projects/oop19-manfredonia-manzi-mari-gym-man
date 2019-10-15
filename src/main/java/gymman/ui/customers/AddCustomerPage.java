package gymman.ui.customers;

import java.io.IOException;
import java.util.Optional;

import gymman.ui.Controller;
import gymman.ui.Page;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

// TODO: Auto-generated Javadoc
/**
 * The Class AddCustomerPage.
 */
public class AddCustomerPage implements Page {

    /** The loader. */
    private final FXMLLoader loader;

    /** The root. */
    private Optional<Pane> root = Optional.empty();

    /**
     * Instantiates a new adds the customer page.
     */
    public AddCustomerPage() {
        this.loader = new FXMLLoader(getClass().getResource("creazioneCliente.fxml"));
    }

    /**
     * Gets the id.
     *
     * @return the id
     */
    @Override
    public String getId() {
        return "page_customer_creation";
    }

    /**
     * Gets the title.
     *
     * @return the title
     */
    @Override
    public String getTitle() {
        return "Create customer";
    }

    /**
     * Checks for menu entry.
     *
     * @return true, if successful
     */
    @Override
    public boolean hasMenuEntry() {
        return false;
    }

    /**
     * Sets the controller.
     *
     * @param controller the new controller
     */
    @Override
    public void setController(final Controller controller) {
        this.loader.setController(controller);
    }

    /**
     * Gets the controller.
     *
     * @return the controller
     */
    @Override
    public Controller getController() {
        return this.loader.getController();
    }

    /**
     * Gets the content.
     *
     * @return the content
     * @throws IOException Signals that an I/O exception has occurred.
     */
    @Override
    public Pane getContent() throws IOException {
        if (!this.root.isPresent()) {
            this.root = Optional.of(this.loader.load());
        }
        return this.root.get();
    }

}
