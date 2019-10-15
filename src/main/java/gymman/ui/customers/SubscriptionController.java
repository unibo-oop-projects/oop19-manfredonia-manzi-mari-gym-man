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

// TODO: Auto-generated Javadoc
/**
 * The Class SubscriptionController.
 */
public class SubscriptionController implements Controller {

    /** The subscription table. */
    @FXML
    private TableView<SubscriptionType> subscriptionTable;

    /** The txt search. */
    @FXML
    private TextField txtSearch;

    /** The btn create. */
    @FXML
    private Button btnCreate;

    /** The name col. */
    @FXML
    private TableColumn<SubscriptionType, String> nameCol;

    /** The description col. */
    @FXML
    private TableColumn<SubscriptionType, String> descriptionCol;

    /** The price col. */
    @FXML
    private TableColumn<SubscriptionType, String> priceCol;

    /** The buttons col. */
    @FXML
    private TableColumn<SubscriptionType, Void> buttonsCol;

    /** The subscription repo. */
    private final SubscriptionTypeRepository subscriptionRepo;

    /** The nav service. */
    private final NavigationService navService;

    /** The auth service. */
    private final AuthService authService;

    /** The create subscription. */
    private final Permission createSubscription = new PermissionImpl("subscription_create", "Creazione abbonamento");

    /** The delete subscription. */
    private final Permission deleteSubscription = new PermissionImpl("subscription_delete", "Cancellazione abbonamento");

    /** The values. */
    private final ObservableList<SubscriptionType> values = FXCollections.observableArrayList();



    /**
     * Instantiates a new subscription controller.
     *
     * @param subscriptionRepo the subscription repo
     * @param navService the nav service
     * @param authService the auth service
     */
    public SubscriptionController(
            final SubscriptionTypeRepository subscriptionRepo,
            final NavigationService navService,
            final AuthService authService
        ) {
            this.subscriptionRepo = subscriptionRepo;
            this.navService = navService;
            this.authService = authService;
            this.authService.registerPermission(createSubscription);
            this.authService.registerPermission(deleteSubscription);
        }


    /**
     * Initialize.
     */
    @FXML
    private void initialize() {
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

        priceCol.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));

        final ButtonsCellFactory<SubscriptionType> buttonsFactory = new ButtonsCellFactory<>(4, 4);

        buttonsFactory.addButton("Modifica",
                this.authService.userHasPermission(createSubscription),
                subscription -> {
            this.navService.getNavParams().set("subscription", subscription);
            this.navService.navigate("page_subscription_creation");
        });

        buttonsFactory.addButton(
                "Elimina",
                this.authService.userHasPermission(deleteSubscription),
                subscription -> {
                    final Alert alertDelete = new Alert(AlertType.CONFIRMATION, "Sicuro di voler eliminare questo abbonamento?", ButtonType.YES, ButtonType.NO);
                    alertDelete.showAndWait();
                    if (alertDelete.getResult().equals(ButtonType.YES)) {
                        subscriptionRepo.remove(subscription);
                        subscriptionTable.getItems().remove(subscription);
                    }
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());

        subscriptionTable.setItems(values);
    }

    /**
     * On search text changed.
     */
    @FXML
    public void onSearchTextChanged() {
        final String text = this.txtSearch.getText().toLowerCase();
        if (this.txtSearch.getText().trim().isEmpty()) {
            this.values.setAll(this.subscriptionRepo.getAll());
            return;
        }
        this.values.setAll(this.subscriptionRepo.searchByName(text));
    }

    /**
     * Handle new subscription.
     */
    @FXML
    private void handleNewSubscription() {
        this.navService.navigate("page_subscription_creation");
    }

    /**
     * On display.
     */
    @Override
    public void onDisplay() {
       /*if(!this.authService.userHasPermission(createSubscription)) {
          this.btnCreate.setDisable(true);
       }*/
       this.values.setAll(this.subscriptionRepo.getItems());
    }
}
