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
    	TableColumn<SubscriptionType,String> usernameCol = new TableColumn<SubscriptionType, String>("username");
    	usernameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

    	TableColumn<SubscriptionType,String> descriptionCol = new TableColumn<SubscriptionType, String>("description");
    	descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

    	TableColumn<SubscriptionType,Double> priceCol = new TableColumn<SubscriptionType, Double>("unitPrice");
    	priceCol.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));

    	TableColumn<SubscriptionType, Void> buttonsCol = new TableColumn<SubscriptionType, Void>();
        final ButtonsCellFactory<SubscriptionType> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Edit", subscription -> {
            this.navService.getNavParams().set("subscription", subscription);
            this.navService.navigate("subscription_creation");
        });

        buttonsFactory.addButton("Delete", customer -> {
            handleDeleteSubscription();
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());

    	subscriptionTable.getColumns().addAll(usernameCol,descriptionCol,priceCol,buttonsCol);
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

    private void handleDeleteSubscription() {
        //int selectedIndex = subscriptionTable.getSelectionModel().getSelectedIndex();
        SubscriptionType s = subscriptionTable.getSelectionModel().getSelectedItem();
        subscriptionRepo.remove(s);
        subscriptionTable.getItems().remove(s);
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
