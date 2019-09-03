package gymman.ui.customers;

import java.time.LocalDate;

import gymman.customers.Customer;
import gymman.customers.CustomerRepository;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class CustomerController implements Controller {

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
    private TableView<Customer> customerTable;

    @FXML
    private Button btnCreate;

    @FXML
    private Button btnDelete;

    @FXML
    private void initialize() {
        TableColumn<Customer,String> firstNameCol = new TableColumn<Customer, String>("firstName");
        firstNameCol.setCellValueFactory(new PropertyValueFactory<>("firstName"));

        TableColumn<Customer,String> lastNameCol = new TableColumn<Customer, String>("lastName");
        lastNameCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));

        TableColumn<Customer,String> fiscalCodeCol = new TableColumn<Customer, String>("fiscalCode");
        fiscalCodeCol.setCellValueFactory(new PropertyValueFactory<>("fiscalCode"));

        TableColumn<Customer,LocalDate> birthdayCol = new TableColumn<Customer, LocalDate>("birthday");
        birthdayCol.setCellValueFactory(new PropertyValueFactory<>("birthday"));

        TableColumn<Customer,String> emailCol = new TableColumn<Customer, String>("email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Customer,String> telephoneNumberCol = new TableColumn<Customer, String>("telephoneNumber");
        telephoneNumberCol.setCellValueFactory(new PropertyValueFactory<>("telephoneNumber"));

        customerTable.getColumns().addAll(firstNameCol,lastNameCol,fiscalCodeCol,birthdayCol,emailCol,telephoneNumberCol);
        customerTable.setItems(values);
    }

    @FXML
    private void handleNewCustomer() {
        this.navService.navigate("customer_creation");
    }

    @FXML
    private void handleDeleteCustomer() {
        //int selectedIndex = subscriptionTable.getSelectionModel().getSelectedIndex();
        Customer cs = customerTable.getSelectionModel().getSelectedItem();
        customerRepo.remove(cs);
        customerTable.getItems().remove(cs);
    }

    @Override
    public void onInit() {
        // TODO Auto-generated method stub

    }

    @Override
    public void onDisplay() {
        this.values.setAll(this.customerRepo.getItems());
    }

}
