package gymman.ui.customers;

import gymman.customers.CustomerRepository;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionType;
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

public class SubscriptionController implements Controller {

    @FXML
    private TableView<SubscriptionType> subscriptionTable;

    @FXML
    private TextField txtSearch;

    @FXML
    private Button btnCreate;

    @FXML
    private Button btnDelete;

    @FXML
    private TableColumn<SubscriptionType, String> nameCol;

    @FXML
    private TableColumn<SubscriptionType, String> descriptionCol;

    @FXML
    private TableColumn<SubscriptionType, String> priceCol;

    @FXML
    private TableColumn<SubscriptionType, Void> buttonsCol;

    private CustomerRepository customerRepo;
    private SubscriptionTypeRepository subscriptionRepo;
    private RegistrationRepository registrationRepo;
    private NavigationService navService;

    private ObservableList<SubscriptionType> values = FXCollections.observableArrayList();



    public SubscriptionController(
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
    	nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

    	descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

    	priceCol.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));

        final ButtonsCellFactory<SubscriptionType> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Modifica", subscription -> {
            this.navService.getNavParams().set("subscription", subscription);
            this.navService.navigate("subscription_creation");
        });

        buttonsFactory.addButton("Elimina", subscription -> {
            subscriptionRepo.remove(subscription);
            subscriptionTable.getItems().remove(subscription);
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());

        subscriptionTable.setItems(values);
    }

    @FXML
    public void onSearchTextChanged() {
        final String text = this.txtSearch.getText();
        if (text.trim().isEmpty()) {
            this.values.setAll(this.subscriptionRepo.getAll());
            return;
        }
        this.values.setAll(this.subscriptionRepo.searchByName(text));
    }

    @FXML
    private void handleNewSubscription() {
        this.navService.navigate("subscription_creation");
    }

    @Override
    public void onDisplay() {
        this.values.setAll(this.subscriptionRepo.getItems());
    }
}
