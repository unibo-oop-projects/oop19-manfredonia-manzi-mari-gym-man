package gymman.ui.customers;

import gymman.customers.CustomerRepositoryImpl;
import gymman.customers.RegistrationRepositoryImpl;
import gymman.customers.SubscriptionTypeImpl;
import gymman.customers.SubscriptionTypeRepositoryImpl;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class SubscriptionController {

    private CustomerRepositoryImpl customerRepo;
    private SubscriptionTypeRepositoryImpl subscriptionRepo;
    private RegistrationRepositoryImpl registrationRepo;

    private ObservableList<SubscriptionTypeImpl> values = FXCollections.observableArrayList();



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
    private TableView<SubscriptionTypeImpl> subscriptionTable;

    @FXML
    private Button btnDelete;

    @FXML
    private void initialize() {
    	TableColumn<SubscriptionTypeImpl,String> usernameCol = new TableColumn<SubscriptionTypeImpl, String>("username");
    	usernameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

    	TableColumn<SubscriptionTypeImpl,String> descriptionCol = new TableColumn<SubscriptionTypeImpl, String>("description");
    	descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

    	TableColumn<SubscriptionTypeImpl,Double> priceCol = new TableColumn<SubscriptionTypeImpl, Double>("unitPrice");
    	priceCol.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));

    	subscriptionTable.getColumns().addAll(usernameCol,descriptionCol,priceCol);
        values.addAll(subscriptionRepo.getItems());
        subscriptionTable.setItems(values);
    }

    @FXML
    private void handleDeleteSubscription() {
        int selectedIndex = subscriptionTable.getSelectionModel().getSelectedIndex();
        SubscriptionTypeImpl s = subscriptionTable.getSelectionModel().getSelectedItem();
        subscriptionRepo.remove(s);
        subscriptionTable.getItems().remove(s);
    }
}
