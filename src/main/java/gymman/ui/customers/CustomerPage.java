package gymman.ui.customers;

import java.io.IOException;
import java.util.Optional;

import gymman.ui.Controller;
import gymman.ui.Page;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

// TODO: Auto-generated Javadoc
/**
 * The Class CustomerPage.
 */
public class CustomerPage implements Page {

    /** The loader. */
    private final FXMLLoader loader;

    /** The root. */
    private Optional<Pane> root = Optional.empty();

    /**
     * Instantiates a new customer page.
     */
    public CustomerPage() {
        this.loader = new FXMLLoader(getClass().getResource("elencoClienti.fxml"));
    }

    /**
     * Gets the id.
     *
     * @return the id
     */
    @Override
    public String getId() {
        return "page_customers_list";
    }

    /**
     * Gets the title.
     *
     * @return the title
     */
    @Override
    public String getTitle() {
        return "Customers list";
    }

    /**
     * Checks for menu entry.
     *
     * @return true, if successful
     */
    @Override
    public boolean hasMenuEntry() {
        return true;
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
