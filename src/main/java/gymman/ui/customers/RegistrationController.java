package gymman.ui.customers;

import java.math.BigDecimal;

import gymman.auth.AuthService;
import gymman.auth.Permission;
import gymman.auth.PermissionImpl;
import gymman.customers.Customer;
import gymman.customers.Registration;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionType;
import gymman.ui.ButtonsCellFactory;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

// TODO: Auto-generated Javadoc
/**
 * The Class RegistrationController.
 */
public class RegistrationController implements Controller {

    /** The registration table. */
    @FXML
    private TableView<Registration> registrationTable;

    /** The subscription col. */
    @FXML
    private TableColumn<Registration, SubscriptionType> subscriptionCol;

    /** The last day col. */
    @FXML
    private TableColumn<Registration, String> lastDayCol;

    /** The buttons col. */
    @FXML
    private TableColumn<Registration, Void> buttonsCol;

    /** The lb duration. */
    @FXML
    private Label lbDuration;

    /** The lb price. */
    @FXML
    private Label lbPrice;

    /** The lb discount. */
    @FXML
    private Label lbDiscount;

    /** The vbox service. */
    @FXML
    private VBox vboxService;

    /** The registration repo. */
    private final RegistrationRepository registrationRepo;

    /** The nav service. */
    private final NavigationService navService;

    /** The auth service. */
    private final AuthService authService;

    /** The edit registration. */
    private final Permission editRegistration = new PermissionImpl("registration_edit", "Modifica una iscrizione");

    /** The delete registration. */
    private final Permission deleteRegistration = new PermissionImpl("registration_delete", "elimina una iscrizione");

    /** The values. */
    private final ObservableList<Registration> values = FXCollections.observableArrayList();


    /**
     * Instantiates a new registration controller.
     *
     * @param registrationRepo the registration repo
     * @param navService the nav service
     * @param authService the auth service
     */
    public RegistrationController(
            final RegistrationRepository registrationRepo,
            final NavigationService navService,
            final AuthService authService
        ) {
            this.registrationRepo = registrationRepo;
            this.navService = navService;
            this.authService = authService;
            this.authService.registerPermission(deleteRegistration);
            this.authService.registerPermission(editRegistration);
        }

    /**
     * Initialize.
     */
    @FXML
    private void initialize() {
        subscriptionCol.setCellValueFactory(new PropertyValueFactory<>("username"));
        lastDayCol.setCellValueFactory(cellData ->
                        new SimpleStringProperty(cellData.getValue().getSigningDate().plusMonths(cellData.getValue().getDuration()).toString()));

        final ButtonsCellFactory<Registration> buttonsFactory = new ButtonsCellFactory<>(4, 4);

        buttonsFactory.addButton("Modifica",
               // this.authService.userHasPermission(editRegistration),
                registration -> {
            this.navService.getNavParams().set("registration", registration);
            this.navService.navigate("page_registration_creation");
        });


        buttonsFactory.addButton("Elimina",
                this.authService.userHasPermission(deleteRegistration),
                registration -> {
                    final Alert alertDelete = new Alert(AlertType.CONFIRMATION, "Sicuro di voler eliminare questa iscrizione?", ButtonType.YES, ButtonType.NO);
                    alertDelete.showAndWait();
                    if (alertDelete.getResult().equals(ButtonType.YES)) {
                        registrationRepo.remove(registration);
                        registrationTable.getItems().remove(registration);
                    }
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());
        registrationTable.setItems(values);
    }

    /**
     * Sets the registration info.
     */
    @FXML
    public void setRegistrationInfo() {
        this.vboxService.getChildren().clear();
        final Registration registration = this.registrationTable.getSelectionModel().getSelectedItem();
        if (registration != null) {
            this.lbDuration.setText(String.valueOf(registration.getDuration()));
            this.lbPrice.setText(String.valueOf(new BigDecimal(registration.getPrice()).setScale(2, BigDecimal.ROUND_UP).doubleValue()));
            this.lbDiscount.setText(String.valueOf(registration.getDiscount() + " %"));

            if (this.vboxService.getChildren().isEmpty() && !registration.getAdditionalService().isEmpty()) {
                registration.getAdditionalService().stream()
                .forEach(c -> this.vboxService.getChildren().add(new Label(" " + c.getName() + " " + String.valueOf(c.getPrice()))));
            }
        }
    }

    public void deselectAllfields() {
        this.lbDuration.setText("");
        this.lbDiscount.setText("");
        this.lbPrice.setText("");
    }

    /**
     * On display.
     */
    @Override
    public void onDisplay() {
        this.deselectAllfields();
        this.vboxService.getChildren().clear();
        final Object customerObj = this.navService.getNavParams().get("customer");
        if (customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            this.values.setAll(this.registrationRepo.getByIDClient(customer.getId()));
            this.navService.getNavParams().set("customer", customer);
        }
   }
}
