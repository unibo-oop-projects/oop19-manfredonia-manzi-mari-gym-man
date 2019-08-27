package gymman.ui.customers;

import gymman.customers.CustomerImpl;
import gymman.customers.CustomerRepositoryImpl;
import gymman.customers.RegistrationImpl;
import gymman.customers.RegistrationRepositoryImpl;
import gymman.customers.SubscriptionTypeImpl;
import gymman.customers.SubscriptionTypeRepositoryImpl;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class SubscriptionController {

    private CustomerRepositoryImpl customerRepo;
    private SubscriptionTypeRepositoryImpl subscriptionRepo;
    private RegistrationRepositoryImpl registrationRepo;

    public SubscriptionController(
            CustomerRepositoryImpl customerRepo,
            SubscriptionTypeRepositoryImpl subscriptionRepo,
            RegistrationRepositoryImpl registrationRepo
        ) {
            this.customerRepo = customerRepo;
            this.subscriptionRepo = subscriptionRepo;
            this.registrationRepo = registrationRepo;
        }

    @FXML
    private TableView<RegistrationImpl> registrationTable;
    @FXML
    private TableColumn<CustomerImpl, String> firstNameColumn;
    @FXML
    private TableColumn<CustomerImpl, String> lastNameColumn;
    @FXML
    private TableColumn<SubscriptionTypeImpl, String> subscriptionColumn;
    @FXML
    private TableColumn<RegistrationImpl, String> deadlineColumn;

    @FXML
    private void initialize() {
        // Initialize the person table with the two columns.
    }
}
