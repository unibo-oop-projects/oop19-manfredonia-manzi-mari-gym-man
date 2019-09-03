package gymman.ui.customers;

import gymman.customers.CustomerRepository;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionType;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.Controller;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class SubscriptionController implements Controller {

    private CustomerRepository customerRepo;
    private SubscriptionTypeRepository subscriptionRepo;
    private RegistrationRepository registrationRepo;

    private ObservableList<SubscriptionType> values = FXCollections.observableArrayList();



    public SubscriptionController(
            CustomerRepository customerRepo,
            SubscriptionTypeRepository subscriptionRepo,
            RegistrationRepository registrationRepo
        ) {
            this.customerRepo = customerRepo;
            this.subscriptionRepo = subscriptionRepo;
            this.registrationRepo = registrationRepo;
        }

    @FXML
    private TableView<SubscriptionType> subscriptionTable;

    @FXML
    private Button btnDelete;

    @FXML
    private void initialize() {
    	TableColumn<SubscriptionType,String> usernameCol = new TableColumn<SubscriptionType, String>("username");
    	usernameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

    	TableColumn<SubscriptionType,String> descriptionCol = new TableColumn<SubscriptionType, String>("description");
    	descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

    	TableColumn<SubscriptionType,Double> priceCol = new TableColumn<SubscriptionType, Double>("unitPrice");
    	priceCol.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));

    	subscriptionTable.getColumns().addAll(usernameCol,descriptionCol,priceCol);
        values.addAll(subscriptionRepo.getItems());
        subscriptionTable.setItems(values);
    }

    @FXML
    private void handleDeleteSubscription() {
        int selectedIndex = subscriptionTable.getSelectionModel().getSelectedIndex();
        SubscriptionType s = subscriptionTable.getSelectionModel().getSelectedItem();
        subscriptionRepo.remove(s);
        subscriptionTable.getItems().remove(s);
    }

    @Override
    public void onInit() {
        // TODO Auto-generated method stub

    }

    @Override
    public void onDisplay() {
        // TODO Auto-generated method stub

    }
}
