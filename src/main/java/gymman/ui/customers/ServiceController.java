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
        TableColumn<AdditionalService,String> nameCol = new TableColumn<AdditionalService, String>("name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<AdditionalService,String> descriptionCol = new TableColumn<AdditionalService, String>("description");
        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));

        TableColumn<AdditionalService,Double> priceCol = new TableColumn<AdditionalService, Double>("price");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        TableColumn<AdditionalService, Void> buttonsCol = new TableColumn<AdditionalService, Void>();
        final ButtonsCellFactory<AdditionalService> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Edit", addService -> {
            this.navService.getNavParams().set("AdditionalService_creation", addService);
            this.navService.navigate("AdditionalService_creation");
        });

        buttonsFactory.addButton("Delete", customer -> {
            handleDeleteService();
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());

        serviceTable.getColumns().addAll(nameCol,descriptionCol,priceCol,buttonsCol);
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

    private void handleDeleteService() {
        //int selectedIndex = subscriptionTable.getSelectionModel().getSelectedIndex();
        AdditionalService s = serviceTable.getSelectionModel().getSelectedItem();
        serviceRepo.remove(s);
        serviceTable.getItems().remove(s);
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
