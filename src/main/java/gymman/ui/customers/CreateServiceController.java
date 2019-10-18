package gymman.ui.customers;

import java.util.Optional;
import gymman.common.DuplicateEntityException;
import gymman.customers.AdditionalService;
import gymman.customers.AdditionalServiceRepository;
import gymman.ui.Controller;
import static gymman.ui.FormHelper.*;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.Pane;

/**
 * The Class CreateServiceController.
 */
public final class CreateServiceController implements Controller {

    /** The add service repo. */
    private final AdditionalServiceRepository addServiceRepo;

    /** The nav service. */
    private final NavigationService navService;

    /** The service. */
    private Optional<AdditionalService> service = Optional.empty();

    /** The txf name. */
    @FXML
    private TextField txfName;

    /** The txa description. */
    @FXML
    private TextArea txaDescription;

    /** The txf price. */
    @FXML
    private TextField txfPrice;

    /** The btn create. */
    @FXML
    private Button btnCreate;

    /** The form. */
    @FXML
    private Pane form;

    /**
     * Instantiates a new creates the service controller.
     *
     * @param addServiceRepo the add service repo
     * @param navService the nav service
     */
    public CreateServiceController(final AdditionalServiceRepository addServiceRepo, final NavigationService navService) {
        this.addServiceRepo = addServiceRepo;
        this.navService = navService;
    }

    /**
     * Gets the name.
     *
     * @return the name
     */
    private String getName() {
        return this.txfName.getText();
    }

    /**
     * Gets the description.
     *
     * @return the description
     */
    private String getDescription() {
        return this.txaDescription.getText();
    }

    /**
     * Gets the price.
     *
     * @return the price
     */
    private String getPrice() {
        return this.txfPrice.getText().trim();
    }

    /**
     * Initialize.
     */
    private void initialize() {
        this.txfPrice.setTextFormatter(new TextFormatter<String>((TextFormatter.Change change) -> {
            final String newText = change.getControlNewText();
            if (newText.matches("^\\d{0,2}+[\\.]{0,1}\\d{0,2}$")) {
                return change;
            }
             return null;

        }));
    }

    /**
     * Creates the service.
     */
    @FXML
    private void createService() {
        this.deselectAllfields();

        this.txfPrice.setText(this.txfPrice.getText().trim());

        final Alert alert = new Alert(AlertType.CONFIRMATION, "Creare il servizio aggiuntivo?", ButtonType.YES, ButtonType.NO);
        alert.showAndWait();
        if (alert.getResult().equals(ButtonType.YES)) {
            try {
                final AdditionalService.AdditionalServiceBuilder addServiceBuilder = AdditionalService.builder()
                    .name(getTextTrimmed(this.txfName).toLowerCase())
                    .description(this.txaDescription.getText().trim())
                    .price(Double.valueOf(getTextTrimmed(this.txfPrice)));
            if (this.service.isPresent()) {
                addServiceBuilder.id(this.service.get().getId());
            }
                this.addServiceRepo.add(addServiceBuilder.build());
                clearForm();
                this.navService.back();
            } catch (DuplicateEntityException e) {
                new Alert(AlertType.WARNING, "Servizio già presente", ButtonType.OK).showAndWait();
            } catch (NumberFormatException e) {
                new Alert(AlertType.ERROR, "Inserito valore non valido nel campo prezzo", ButtonType.OK).showAndWait();
            }
        }
    }

    /**
     * Clear all.
     */
    private void clearForm() {
        this.txfName.clear();
        this.txaDescription.clear();
        this.txfPrice.clear();
    }

    /**
     * Deselect all fields.
     */
    private void deselectAllfields() {
        this.txfName.setStyle("");
        this.txaDescription.setStyle("");
        this.txfPrice.setStyle("");
    }

    /**
     * On text change.
     */
    @FXML
    private void onTextChange() {
        this.btnCreate.setDisable(!isFilledOut(this.form));
    }

    /**
     * Method to set the information of additional service to modify when this page is opened up.
     */
    @Override
    public void onDisplay() {
        this.service = Optional.empty();
        this.btnCreate.setDisable(true);
        this.deselectAllfields();
        this.clearForm();
        final Object addServiceObj = this.navService.getNavParams().get("addService");
        if (addServiceObj != null && AdditionalService.class.isInstance(addServiceObj)) {
            final AdditionalService service = AdditionalService.class.cast(addServiceObj);
            this.service = Optional.of(service);
            this.txfName.setText(service.getName());
            this.txaDescription.setText(service.getDescription());
            this.txfPrice.setText(String.valueOf(service.getPrice()));
        }

    }

}
