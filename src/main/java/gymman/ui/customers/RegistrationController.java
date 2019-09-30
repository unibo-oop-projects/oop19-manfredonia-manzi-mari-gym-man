package gymman.ui.customers;

import java.util.Optional;

import gymman.customers.Customer;
import gymman.customers.CustomerRepository;
import gymman.customers.Registration;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionType;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.ButtonsCellFactory;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class RegistrationController implements Controller {

    @FXML
    private TableView<Registration> registrationTable;

    @FXML
    private TableColumn<Registration, SubscriptionType> subscriptionCol;

    @FXML
    private TableColumn<Registration, String> lastDayCol;

    @FXML
    private TableColumn<Registration, Void> buttonsCol;

    @FXML
    private Label lbDuration;

    @FXML
    private Label lbPrice;

    @FXML
    private Label lbDiscount;

    private CustomerRepository customerRepo;
    private SubscriptionTypeRepository subscriptionRepo;
    private RegistrationRepository registrationRepo;
    private NavigationService navService;
    private Optional<Customer> customer = Optional.empty();
    private Optional<String> id = Optional.empty();

    private ObservableList<Registration> values = FXCollections.observableArrayList();

    public RegistrationController(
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
        subscriptionCol.setCellValueFactory(new PropertyValueFactory<>("username"));
        lastDayCol.setCellValueFactory(cellData->
                        new SimpleStringProperty(cellData.getValue().getSigningDate().plusMonths(cellData.getValue().getDuration()).toString()));

        final ButtonsCellFactory<Registration> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Modifica", registration -> {
            this.navService.getNavParams().set("registration", registration);
            this.navService.navigate("registration_creation");
        });


        buttonsFactory.addButton("Elimina", registration -> {
            registrationRepo.remove(registration);
            registrationTable.getItems().remove(registration);
        });

        buttonsCol.setCellFactory(buttonsFactory.getFactory());
        registrationTable.setItems(values);
    }

    @FXML
    public void setRegistrationInfo() {
        Registration registration = this.registrationTable.getSelectionModel().getSelectedItem();
        this.lbDuration.setText(String.valueOf(registration.getDuration()));
        this.lbPrice.setText(String.valueOf(registration.getPrice()));
        this.lbDiscount.setText(String.valueOf(registration.getDiscount()+" %"));
    }

    @Override
    public void onDisplay() {
        this.lbDuration.setText("");
        this.lbDiscount.setText("");
        this.lbPrice.setText("");
        final Object customerObj = this.navService.getNavParams().get("customer");
        if (customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            this.customer = Optional.of(customer);
            this.values.setAll(this.registrationRepo.getByIDClient(customer.getId()));
        }
   }
}
