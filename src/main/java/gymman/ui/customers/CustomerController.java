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
        TableColumn<Customer,String> usernameCol = new TableColumn<Customer, String>("username");
        usernameCol.setCellValueFactory(new PropertyValueFactory<>("username"));

        TableColumn<Customer,String> firstnameCol = new TableColumn<Customer, String>("firstname");
        firstnameCol.setCellValueFactory(new PropertyValueFactory<>("firstname"));

        TableColumn<Customer,String> lastnameCol = new TableColumn<Customer, String>("lastname");
        lastnameCol.setCellValueFactory(new PropertyValueFactory<>("lastname"));

        TableColumn<Customer,String> fiscalCodeCol = new TableColumn<Customer, String>("fiscalCode");
        fiscalCodeCol.setCellValueFactory(new PropertyValueFactory<>("fiscalCode"));

        TableColumn<Customer,LocalDate> birthdateCol = new TableColumn<Customer, LocalDate>("birthdate");
        birthdateCol.setCellValueFactory(new PropertyValueFactory<>("birthdate"));

        TableColumn<Customer,String> emailCol = new TableColumn<Customer, String>("email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Customer,String> telephoneNumberCol = new TableColumn<Customer, String>("telephoneNumber");
        telephoneNumberCol.setCellValueFactory(new PropertyValueFactory<>("telephoneNumber"));

        TableColumn<Customer, Void> buttonsCol = new TableColumn<Customer, Void>();
        final ButtonsCellFactory<Customer> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Edit", customer -> {
            this.navService.getNavParams().set("customer", customer);
            this.navService.navigate("customer_creation");
        });

        buttonsFactory.addButton("New registration", customer -> {
            this.navService.getNavParams().set("customer", customer);
            this.navService.navigate("registration_creation");
        });

        buttonsFactory.addButton("Delete", customer -> {
            handleDeleteCustomer();
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());

        customerTable.getColumns().addAll(usernameCol,firstnameCol,lastnameCol,fiscalCodeCol,birthdateCol,emailCol,telephoneNumberCol,buttonsCol);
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


    private void handleDeleteCustomer() {
        //int selectedIndex = subscriptionTable.getSelectionModel().getSelectedIndex();
        Customer cs = customerTable.getSelectionModel().getSelectedItem();
        customerRepo.remove(cs);
        customerTable.getItems().remove(cs);
    }

    @Override
    public void onDisplay() {
        this.values.setAll(this.customerRepo.getItems());
    }

}
