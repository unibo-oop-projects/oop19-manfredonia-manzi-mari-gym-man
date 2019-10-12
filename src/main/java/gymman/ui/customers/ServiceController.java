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

public class ServiceController implements Controller {

    @FXML
    private TableView<AdditionalService> serviceTable;

    @FXML
    private TextField txfSearch;

    @FXML
    private Button btnCreate;

    @FXML
    private TableColumn<AdditionalService, String> nameCol;

    @FXML
    private TableColumn<AdditionalService, String> descriptionCol;

    @FXML
    private TableColumn<AdditionalService,Double> priceCol;

    @FXML
    private TableColumn<AdditionalService, Void> buttonsCol;

    private AdditionalServiceRepository serviceRepo;
    private NavigationService navService;
    private AuthService authService;
    private Permission createService = new PermissionImpl("create_service", "Creazione servizio aggiuntivo");
    private Permission deleteService = new PermissionImpl("delete_service", "Cancellazione servizio aggiuntivo");

    private ObservableList<AdditionalService> values = FXCollections.observableArrayList();

    public ServiceController(AdditionalServiceRepository serviceRepo,
                              NavigationService navService,
                              AuthService authService
            ) {
        this.serviceRepo=serviceRepo;
        this.navService=navService;
        this.authService = authService;
        this.authService.registerPermission(createService);
        this.authService.registerPermission(deleteService);

    }

    @FXML
    private void initialize() {
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        final ButtonsCellFactory<AdditionalService> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Modifica",
                this.authService.userHasPermission(createService),
                addService -> {
            this.navService.getNavParams().set("AdditionalService_creation", addService);
            this.navService.navigate("AdditionalService_creation");
        });

        buttonsFactory.addButton("Elimina",
                this.authService.userHasPermission(deleteService),
                service -> {
                    Alert del = new Alert(AlertType.CONFIRMATION, "Sicuro di voler eliminare questo servizio?", ButtonType.YES,ButtonType.NO);
                    del.showAndWait();
                    if(del.getResult().equals(ButtonType.YES)) {
                        serviceRepo.remove(service);
                        serviceTable.getItems().remove(service);
                    }
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());

        serviceTable.setItems(values);
    }

    @FXML
    public void onSearchTextChanged() {
        final String text = this.txfSearch.getText();
        if (text.trim().isEmpty()) {
            this.values.setAll(this.serviceRepo.getAll());
            return;
        }
        this.values.setAll(this.serviceRepo.searchByName(text));
    }

    @FXML
    private void handleNewService() {
        this.navService.navigate("AdditionalService_creation");
    }


    @Override
    public void onDisplay() {
        if(!this.authService.userHasPermission(createService)) {
            this.btnCreate.setDisable(true);
        }
        this.values.setAll(this.serviceRepo.getList());
    }

}
