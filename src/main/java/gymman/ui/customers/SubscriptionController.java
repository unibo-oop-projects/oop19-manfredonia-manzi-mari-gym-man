package gymman.ui.customers;

import gymman.auth.AuthService;
import gymman.auth.Permission;
import gymman.auth.PermissionImpl;
import gymman.customers.SubscriptionType;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.ButtonsCellFactory;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;

public class SubscriptionController implements Controller {

    @FXML
    private TableView<SubscriptionType> subscriptionTable;

    @FXML
    private TextField txtSearch;

    @FXML
    private Button btnCreate;

    @FXML
    private TableColumn<SubscriptionType, String> nameCol;

    @FXML
    private TableColumn<SubscriptionType, String> descriptionCol;

    @FXML
    private TableColumn<SubscriptionType, String> priceCol;

    @FXML
    private TableColumn<SubscriptionType, Void> buttonsCol;

    private SubscriptionTypeRepository subscriptionRepo;
    private NavigationService navService;
    private AuthService authService;
    private Permission createSubscription = new PermissionImpl("create_subscription", "Creazione abbonamento");
    private Permission deleteSubscription = new PermissionImpl("delete_subscription", "Cancellazione abbonamento");

    private ObservableList<SubscriptionType> values = FXCollections.observableArrayList();



    public SubscriptionController(
            SubscriptionTypeRepository subscriptionRepo,
            NavigationService navService,
            AuthService authService
        ) {
            this.subscriptionRepo = subscriptionRepo;
            this.navService = navService;
            this.authService = authService;
            this.authService.registerPermission(createSubscription);
            this.authService.registerPermission(deleteSubscription);
        }


    @FXML
    private void initialize() {
    	nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

    	descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

    	priceCol.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));

        final ButtonsCellFactory<SubscriptionType> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Modifica",
                this.authService.userHasPermission(createSubscription),
                subscription -> {
            this.navService.getNavParams().set("subscription", subscription);
            this.navService.navigate("subscription_creation");
        });

        buttonsFactory.addButton(
                "Elimina",
                this.authService.userHasPermission(deleteSubscription),
                subscription -> {
                    Alert del = new Alert(AlertType.CONFIRMATION, "Sicuro di voler eliminare questo abbonamento?", ButtonType.YES,ButtonType.NO);
                    del.showAndWait();
                    if(del.getResult().equals(ButtonType.YES)) {
                        subscriptionRepo.remove(subscription);
                        subscriptionTable.getItems().remove(subscription);
                    }
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());

        subscriptionTable.setItems(values);
    }

    @FXML
    public void onSearchTextChanged() {
        final String text = this.txtSearch.getText();
        if (this.txtSearch.getText().trim().isEmpty()) {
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
       /*if(!this.authService.userHasPermission(createSubscription)) {
          this.btnCreate.setDisable(true);
       }*/
       this.values.setAll(this.subscriptionRepo.getItems());
    }
}
