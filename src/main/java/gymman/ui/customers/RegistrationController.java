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

public class RegistrationController implements Controller {

    @FXML
    private TableView<Registration> registrationTable;

    @FXML
    private TableColumn<Registration, SubscriptionType> subscriptionCol;

    @FXML
    private TableColumn<Registration, String> lastDayCol;

    @FXML
    private TableColumn<Registration, Void> buttonsCol;

    @FXML
    private Label lbDuration;

    @FXML
    private Label lbPrice;

    @FXML
    private Label lbDiscount;

    @FXML
    private VBox vboxService;

    private RegistrationRepository registrationRepo;
    private NavigationService navService;
    private AuthService authService;
    private Permission editRegistration = new PermissionImpl("edit_registration", "Modifica una iscrizione");
    private Permission deleteRegistration = new PermissionImpl("delete_registration", "elimina una iscrizione");

    private ObservableList<Registration> values = FXCollections.observableArrayList();


    public RegistrationController(
            RegistrationRepository registrationRepo,
            NavigationService navService,
            AuthService authService
        ) {
            this.registrationRepo = registrationRepo;
            this.navService = navService;
            this.authService = authService;
            this.authService.registerPermission(deleteRegistration);
            this.authService.registerPermission(editRegistration);
        }

    @FXML
    private void initialize() {
        subscriptionCol.setCellValueFactory(new PropertyValueFactory<>("username"));
        lastDayCol.setCellValueFactory(cellData->
                        new SimpleStringProperty(cellData.getValue().getSigningDate().plusMonths(cellData.getValue().getDuration()).toString()));

        final ButtonsCellFactory<Registration> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Modifica",
                this.authService.userHasPermission(editRegistration),
                registration -> {
            this.navService.getNavParams().set("registration", registration);
            this.navService.navigate("registration_creation");
        });


        buttonsFactory.addButton("Elimina",
                this.authService.userHasPermission(deleteRegistration),
                registration -> {
                    Alert del = new Alert(AlertType.CONFIRMATION, "Sicuro di voler eliminare questa iscrizione?", ButtonType.YES,ButtonType.NO);
                    del.showAndWait();
                    if(del.getResult().equals(ButtonType.YES)) {
                        registrationRepo.remove(registration);
                        registrationTable.getItems().remove(registration);
                    }
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());
        registrationTable.setItems(values);
    }

    @FXML
    public void setRegistrationInfo() {
        this.vboxService.getChildren().clear();
        Registration registration = this.registrationTable.getSelectionModel().getSelectedItem();
        this.lbDuration.setText(String.valueOf(registration.getDuration()));
        this.lbPrice.setText(String.valueOf(new BigDecimal(registration.getPrice()).setScale(2 , BigDecimal.ROUND_UP).doubleValue()));
        this.lbDiscount.setText(String.valueOf(registration.getDiscount()+" %"));
        if(this.vboxService.getChildren().isEmpty()) {
            registration.getAdditionalService().stream().forEach(c->this.vboxService.getChildren().add(new Label(" "+c.getName()+" "+String.valueOf(c.getPrice()))));
        }
    }

    @Override
    public void onDisplay() {
        this.lbDuration.setText("");
        this.lbDiscount.setText("");
        this.lbPrice.setText("");
        this.vboxService.getChildren().clear();
        final Object customerObj = this.navService.getNavParams().get("customer");
        if (customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            this.values.setAll(this.registrationRepo.getByIDClient(customer.getId()));
        }
   }
}
