package gymman.ui.customers;

import gymman.auth.AuthService;
import gymman.auth.Permission;
import gymman.auth.PermissionImpl;
import gymman.customers.AdditionalService;
import gymman.customers.AdditionalServiceRepository;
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
 * The Class ServiceController.
 */
public class ServiceController implements Controller {

    /** The service table. */
    @FXML
    private TableView<AdditionalService> serviceTable;

    /** The txf search. */
    @FXML
    private TextField txfSearch;

    /** The btn create. */
    @FXML
    private Button btnCreate;

    /** The name col. */
    @FXML
    private TableColumn<AdditionalService, String> nameCol;

    /** The description col. */
    @FXML
    private TableColumn<AdditionalService, String> descriptionCol;

    /** The price col. */
    @FXML
    private TableColumn<AdditionalService, Double> priceCol;

    /** The buttons col. */
    @FXML
    private TableColumn<AdditionalService, Void> buttonsCol;

    /** The service repo. */
    private final AdditionalServiceRepository serviceRepo;

    /** The nav service. */
    private final NavigationService navService;

    /** The auth service. */
    private final AuthService authService;

    /** The create service. */
    private final Permission createService = new PermissionImpl("service_create", "Creazione servizio aggiuntivo");

    /** The delete service. */
    private final Permission deleteService = new PermissionImpl("service_delete", "Cancellazione servizio aggiuntivo");

    /** The values. */
    private final ObservableList<AdditionalService> values = FXCollections.observableArrayList();

    /**
     * Instantiates a new service controller.
     *
     * @param serviceRepo the service repo
     * @param navService the nav service
     * @param authService the auth service
     */
    public ServiceController(final AdditionalServiceRepository serviceRepo,
                              final NavigationService navService,
                              final AuthService authService
            ) {
        this.serviceRepo = serviceRepo;
        this.navService = navService;
        this.authService = authService;
        this.authService.registerPermission(createService);
        this.authService.registerPermission(deleteService);

    }

    /**
     * Initialize.
     */
    @FXML
    private void initialize() {
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        final ButtonsCellFactory<AdditionalService> buttonsFactory = new ButtonsCellFactory<>(4, 4);

        buttonsFactory.addButton("Modifica",
                this.authService.userHasPermission(createService),
                addService -> {
            this.navService.getNavParams().set("AdditionalService_creation", addService);
            this.navService.navigate("page_additionalService_creation");
        });

        buttonsFactory.addButton("Elimina",
                this.authService.userHasPermission(deleteService),
                service -> {
                    final Alert alertDelete = new Alert(AlertType.CONFIRMATION, "Sicuro di voler eliminare questo servizio?", ButtonType.YES, ButtonType.NO);
                    alertDelete.showAndWait();
                    if (alertDelete.getResult().equals(ButtonType.YES)) {
                        serviceRepo.remove(service);
                        serviceTable.getItems().remove(service);
                    }
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());

        serviceTable.setItems(values);
    }

    /**
     * On search text changed.
     */
    @FXML
    public void onSearchTextChanged() {
        final String text = this.txfSearch.getText().toLowerCase();
        if (text.trim().isEmpty()) {
            this.values.setAll(this.serviceRepo.getAll());
            return;
        }
        this.values.setAll(this.serviceRepo.searchByName(text));
    }

    /**
     * Handle new service.
     */
    @FXML
    private void handleNewService() {
        this.navService.navigate("page_additionalService_creation");
    }


    /**
     * On display.
     */
    @Override
    public void onDisplay() {
        /*if(!this.authService.userHasPermission(createService)) {
            this.btnCreate.setDisable(true);
        }*/
        this.values.setAll(this.serviceRepo.getList());
    }

}
