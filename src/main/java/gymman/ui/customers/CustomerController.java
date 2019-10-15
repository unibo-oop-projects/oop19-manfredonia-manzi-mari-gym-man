package gymman.ui.customers;

import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import gymman.auth.AuthService;
import gymman.auth.Permission;
import gymman.auth.PermissionImpl;
import gymman.customers.Customer;
import gymman.customers.Customer.Gender;
import gymman.customers.CustomerRepository;
import gymman.ui.ButtonsCellFactory;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

// TODO: Auto-generated Javadoc
/**
 * The Class CustomerController.
 */
public class CustomerController implements Controller {

    /** The txt search. */
    @FXML
    private TextField txtSearch;

    /** The customer table. */
    @FXML
    private TableView<Customer> customerTable;

    /** The btn create. */
    @FXML
    private Button btnCreate;

    /** The username col. */
    @FXML
    private TableColumn<Customer, String> usernameCol;

    /** The firstname col. */
    @FXML
    private TableColumn<Customer, String> firstnameCol;

    /** The lastname col. */
    @FXML
    private TableColumn<Customer, String> lastnameCol;

    @FXML
    private TableColumn<Customer, Gender> genderCol;

    /** The fiscal code col. */
    @FXML
    private TableColumn<Customer, String> fiscalCodeCol;

    /** The birthdate col. */
    @FXML
    private TableColumn<Customer, String> birthdateCol;

    /** The email col. */
    @FXML
    private TableColumn<Customer, String> emailCol;

    /** The telephone number col. */
    @FXML
    private TableColumn<Customer, String> telephoneNumberCol;

    /** The buttons col. */
    @FXML
    private TableColumn<Customer, Void> buttonsCol;

    /** The customer repo. */
    private final CustomerRepository customerRepo;

    /** The nav service. */
    private final NavigationService navService;

    /** The auth service. */
    private final AuthService authService;

    /** The create customer. */
    private final Permission createCustomer = new PermissionImpl("customer_create", "Creazione cliente");

    /** The delete customer. */
    private final Permission deleteCustomer = new PermissionImpl("customer_delete", "Cancellazione cliente");

    /** The create registration. */
    private final Permission createRegistration = new PermissionImpl("registration_create", "Creazione iscrizione");



    /** The values. */
    private final ObservableList<Customer> values = FXCollections.observableArrayList();

    /**
     * Instantiates a new customer controller.
     *
     * @param customerRepo the customer repo
     * @param navService the nav service
     * @param authService the auth service
     */
    public CustomerController(
            final CustomerRepository customerRepo,
            final NavigationService navService,
            final AuthService authService
        ) {
            this.customerRepo = customerRepo;
            this.navService = navService;
            this.authService = authService;
            this.authService.registerPermission(createCustomer);
            this.authService.registerPermission(createRegistration);
            this.authService.registerPermission(deleteCustomer);
        }

    /**
     * Initialize.
     */
    @FXML
    private void initialize() {
        usernameCol.setCellValueFactory(new PropertyValueFactory<>("username"));

        firstnameCol.setCellValueFactory(new PropertyValueFactory<>("firstname"));

        lastnameCol.setCellValueFactory(new PropertyValueFactory<>("lastname"));

        fiscalCodeCol.setCellValueFactory(new PropertyValueFactory<>("fiscalCode"));

        genderCol.setCellValueFactory(new PropertyValueFactory<>("gender"));

        birthdateCol.setCellValueFactory(cellData ->
                                    new SimpleStringProperty(cellData.getValue().getBirthdate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))));

        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        telephoneNumberCol.setCellValueFactory(new PropertyValueFactory<>("telephoneNumber"));

        final ButtonsCellFactory<Customer> buttonsFactory = new ButtonsCellFactory<>(4, 4);

        buttonsFactory.addButton(
            "Modifica"/*,
            this.authService.userHasPermission(createCustomer)*/,
            customer -> {
                this.navService.getNavParams().set("customer", customer);
                this.navService.navigate("page_customer_creation");
        });

        buttonsFactory.addButton(
            "Nuova iscrizione",
            //this.authService.userHasPermission(createRegistration),
            customer -> {
            this.navService.getNavParams().set("customer", customer);
            this.navService.navigate("page_registration_creation");
        });

        buttonsFactory.addButton("Mostra iscrizioni", customer -> {
            this.navService.getNavParams().set("customer", customer);
            this.navService.navigate("page_registrations_list");
        });

        buttonsFactory.addButton("Elimina",
                this.authService.userHasPermission(deleteCustomer),
                customer -> {
                    final Alert alertDelete = new Alert(AlertType.CONFIRMATION, "Sicuro di voler eliminare questo cliente", ButtonType.YES, ButtonType.NO);
                    alertDelete.showAndWait();
                    if (alertDelete.getResult().equals(ButtonType.YES)) {
                        customerRepo.remove(customer);
                        customerTable.getItems().remove(customer);
                    }
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());
        customerTable.setItems(values);
    }

    /**
     * On search text changed.
     */
    @FXML
    public void onSearchTextChanged() {
        final String text = this.txtSearch.getText().toLowerCase();
        if (text.trim().isEmpty()) {
            this.values.setAll(this.customerRepo.getAll());
            return;
        }
        this.values.setAll(Stream.of(this.customerRepo.searchByUserName(text).stream(),
                this.customerRepo.searchByFirstName(text).stream(),
                this.customerRepo.searchByLastName(text).stream()).flatMap(e -> e).distinct().collect(Collectors.toList()));

    }

    /**
     * Handle new customer.
     */
    @FXML
    private void handleNewCustomer() {
        this.navService.navigate("page_customer_creation");
    }

    /**
     * On display.
     */
    @Override
    public void onDisplay() {
        /*if(!this.authService.userHasPermission(createCustomer)) {
            this.btnCreate.setDisable(true);
        }*/
        this.values.setAll(this.customerRepo.getItems());
    }

}
