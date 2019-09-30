package gymman.ui.customers;

import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import gymman.customers.Customer;
import gymman.customers.CustomerRepository;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.ButtonsCellFactory;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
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
    private TableColumn<Customer, LocalDate> birthdateCol;

    @FXML
    private TableColumn<Customer, String> emailCol;

    @FXML
    private TableColumn<Customer, String> telephoneNumberCol;

    @FXML
    private TableColumn<Customer, Void> buttonsCol;

    private CustomerRepository customerRepo;
    private SubscriptionTypeRepository subscriptionRepo;
    private RegistrationRepository registrationRepo;
    private NavigationService navService;

    private ObservableList<Customer> values = FXCollections.observableArrayList();

    public CustomerController(
            CustomerRepository customerRepo,
            SubscriptionTypeRepository subscriptionRepo,
            RegistrationRepository registrationRepo,
            NavigationService navService
        ) {
            this.customerRepo = customerRepo;
            this.subscriptionRepo = subscriptionRepo;
            this.registrationRepo = registrationRepo;
            this.navService = navService;
        }

    @FXML
    private void initialize() {
        usernameCol.setCellValueFactory(new PropertyValueFactory<>("username"));

        firstnameCol.setCellValueFactory(new PropertyValueFactory<>("firstname"));

        lastnameCol.setCellValueFactory(new PropertyValueFactory<>("lastname"));

        fiscalCodeCol.setCellValueFactory(new PropertyValueFactory<>("fiscalCode"));

        birthdateCol.setCellValueFactory(new PropertyValueFactory<>("birthdate"));

        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        telephoneNumberCol.setCellValueFactory(new PropertyValueFactory<>("telephoneNumber"));

        final ButtonsCellFactory<Customer> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Modifica", customer -> {
            this.navService.getNavParams().set("customer", customer);
            this.navService.navigate("customer_creation");
        });

        buttonsFactory.addButton("Nuova iscrizione", customer -> {
            this.navService.getNavParams().set("customer", customer);
            this.navService.navigate("registration_creation");
        });

        buttonsFactory.addButton("Mostra iscrizioni", customer -> {
            this.navService.getNavParams().set("customer", customer);
            this.navService.navigate("registrations_list");
        });

        buttonsFactory.addButton("Elimina", customer -> {
            customerRepo.remove(customer);
            customerTable.getItems().remove(customer);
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
        this.values.setAll(this.customerRepo.getItems());
    }

}
