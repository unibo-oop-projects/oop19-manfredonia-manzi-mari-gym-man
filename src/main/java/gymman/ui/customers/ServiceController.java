package gymman.ui.customers;

import gymman.customers.AdditionalService;
import gymman.customers.AdditionalServiceRepository;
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

public class ServiceController implements Controller {

    @FXML
    private TableView<AdditionalService> serviceTable;

    @FXML
    private TextField txfSearch;

    @FXML
    private Button btnCreate;

    @FXML
    private Button btnDelete;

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

    private ObservableList<AdditionalService> values = FXCollections.observableArrayList();

    public ServiceController(AdditionalServiceRepository serviceRepo,
                              NavigationService navService
            ) {
        this.serviceRepo=serviceRepo;
        this.navService=navService;

    }

    @FXML
    private void initialize() {
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        final ButtonsCellFactory<AdditionalService> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Modifica", addService -> {
            this.navService.getNavParams().set("AdditionalService_creation", addService);
            this.navService.navigate("AdditionalService_creation");
        });

        buttonsFactory.addButton("Elimina", service -> {
            serviceRepo.remove(service);
            serviceTable.getItems().remove(service);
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
        this.values.setAll(this.serviceRepo.getList());
    }

}
