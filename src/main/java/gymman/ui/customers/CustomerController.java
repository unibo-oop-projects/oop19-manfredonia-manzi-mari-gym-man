package gymman.ui.customers;

import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import gymman.auth.AuthService;
import gymman.auth.Permission;
import gymman.auth.PermissionImpl;
import gymman.customers.Customer;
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

public class CustomerController implements Controller {

    @FXML
    private TextField txtSearch;

    @FXML
    private TableView<Customer> customerTable;

    @FXML
    private Button btnCreate;

    @FXML
    private TableColumn<Customer, String> usernameCol;

    @FXML
    private TableColumn<Customer, String> firstnameCol;

    @FXML
    private TableColumn<Customer, String> lastnameCol;

    @FXML
    private TableColumn<Customer, String> fiscalCodeCol;

    @FXML
    private TableColumn<Customer, String> birthdateCol;

    @FXML
    private TableColumn<Customer, String> emailCol;

    @FXML
    private TableColumn<Customer, String> telephoneNumberCol;

    @FXML
    private TableColumn<Customer, Void> buttonsCol;

    private CustomerRepository customerRepo;
    private NavigationService navService;
    private AuthService authService;
    private Permission createCustomer = new PermissionImpl("create_customer", "Creazione cliente");
    private Permission deleteCustomer = new PermissionImpl("delete_customer", "Cancellazione cliente");
    private Permission createRegistration = new PermissionImpl("create_registration", "Creazione iscrizione");



    private ObservableList<Customer> values = FXCollections.observableArrayList();

    public CustomerController(
            CustomerRepository customerRepo,
            NavigationService navService,
            AuthService authService
        ) {
            this.customerRepo = customerRepo;
            this.navService = navService;
            this.authService = authService;
            this.authService.registerPermission(createCustomer);
            this.authService.registerPermission(createRegistration);
            this.authService.registerPermission(deleteCustomer);
        }

    @FXML
    private void initialize() {
        usernameCol.setCellValueFactory(new PropertyValueFactory<>("username"));

        firstnameCol.setCellValueFactory(new PropertyValueFactory<>("firstname"));

        lastnameCol.setCellValueFactory(new PropertyValueFactory<>("lastname"));

        fiscalCodeCol.setCellValueFactory(new PropertyValueFactory<>("fiscalCode"));

        birthdateCol.setCellValueFactory(cellData->
                                    new SimpleStringProperty(cellData.getValue().getBirthdate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))));

        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        telephoneNumberCol.setCellValueFactory(new PropertyValueFactory<>("telephoneNumber"));

        final ButtonsCellFactory<Customer> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton(
            "Modifica",
            this.authService.userHasPermission(createCustomer),
            customer -> {
                this.navService.getNavParams().set("customer", customer);
                this.navService.navigate("customer_creation");
        });

        buttonsFactory.addButton(
            "Nuova iscrizione",
            //this.authService.userHasPermission(createRegistration),
            customer -> {
            this.navService.getNavParams().set("customer", customer);
            this.navService.navigate("registration_creation");
        });

        buttonsFactory.addButton("Mostra iscrizioni", customer -> {
            this.navService.getNavParams().set("customer", customer);
            this.navService.navigate("registrations_list");
        });

        buttonsFactory.addButton("Elimina",
                this.authService.userHasPermission(deleteCustomer),
                customer -> {
                    Alert del = new Alert(AlertType.CONFIRMATION, "Sicuro di voler eliminare questo cliente", ButtonType.YES,ButtonType.NO);
                    del.showAndWait();
                    if(del.getResult().equals(ButtonType.YES)) {
                        customerRepo.remove(customer);
                        customerTable.getItems().remove(customer);
                    }
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());
        customerTable.setItems(values);
    }

    @FXML
    public void onSearchTextChanged() {
        final String text = this.txtSearch.getText();
        if (text.trim().isEmpty()) {
            this.values.setAll(this.customerRepo.getAll());
            return;
        }
        this.values.setAll(Stream.of(this.customerRepo.searchByUserName(text).stream(),
                this.customerRepo.searchByFirstName(text).stream(),
                this.customerRepo.searchByLastName(text).stream()).flatMap(e->e).distinct().collect(Collectors.toList()));

    }

    @FXML
    private void handleNewCustomer() {
        this.navService.navigate("customer_creation");
    }

    @Override
    public void onDisplay() {
        /*if(!this.authService.userHasPermission(createCustomer)) {
            this.btnCreate.setDisable(true);
        }*/
        this.values.setAll(this.customerRepo.getItems());
    }

}
