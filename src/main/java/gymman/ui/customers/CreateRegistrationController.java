package gymman.ui.customers;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.customers.AdditionalService;
import gymman.customers.AdditionalServiceRepository;
import gymman.customers.Customer;
import gymman.customers.CustomerRepository;
import gymman.customers.InvalidValueException;
import gymman.customers.Registration;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionType;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import gymman.ui.selectable_list.SelectableList;
import javafx.collections.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

public class CreateRegistrationController implements Controller {

    private CustomerRepository customerRepo;
    private SubscriptionTypeRepository subscriptionRepo;
    private RegistrationRepository registrationRepo;
    private AdditionalServiceRepository serviceRepo;
    private NavigationService navService;
    private Optional<Customer> customer;
    private Optional<Registration> registration = Optional.empty();

    public CreateRegistrationController(
        CustomerRepository customerRepo,
        SubscriptionTypeRepository subscriptionRepo,
        RegistrationRepository registrationRepo,
        AdditionalServiceRepository serviceRepo,
        NavigationService navService
    ) {
        this.customerRepo = customerRepo;
        this.subscriptionRepo = subscriptionRepo;
        this.registrationRepo = registrationRepo;
        this.serviceRepo = serviceRepo;
        this.navService = navService;
    }


    @FXML
    private Button btnCreate;

    @FXML
    private Label lbCustomer;

    @FXML
    private Label lbBirthDate;

    @FXML
    private TextField txfDuration;

    @FXML
    private TextField labelForPrice;

    @FXML
    private TextField txfDiscount;

    @FXML
    private DatePicker dtpStartDay;

    @FXML
    private ComboBox<String> cmbSubscription;

    @FXML
    private SelectableList<AdditionalService> lstAdditionalService;

    public void initialize() {
        this.txfDuration.setTextFormatter(new TextFormatter<String>((TextFormatter.Change change)-> {
            String newText = change.getControlNewText();
            if(!newText.matches("[0-9]*") || newText.length()>2) {
                return null;
            } else {
                return change;
            }
        }));

        this.txfDiscount.setTextFormatter(new TextFormatter<String>((TextFormatter.Change change)-> {
            String newText = change.getControlNewText();
            if(!newText.matches("^\\d{0,2}+[\\.]{0,1}\\d{0,2}$")) {
                return null;
            } else {
                return change;
            }
        }));
    }

    public void highlight(Control cont) {
        cont.setStyle("-fx-border-color: red");
    }

    public void create(){
        this.cmbSubscription.setStyle("");
        this.txfDuration.setStyle("");
        this.dtpStartDay.setStyle("");
        if (!this.isFilledOut()) {

        }else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "confermare iscrizione", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult().equals(ButtonType.YES)) {
                try {
                    Registration.RegistrationBuilder registrationBuilder=Registration.builder()
                            .username(customer.get().getUsername())
                            .type(subscriptionRepo.getByName(this.cmbSubscription.getValue()).get())
                            .IDClient(customer.get().getId())
                            .signingDate(this.dtpStartDay.getValue())
                            .discount(Double.valueOf(this.txfDiscount.getText()))
                            .duration(Integer.valueOf(this.txfDuration.getText()))
                            .additionalService(this.lstAdditionalService.getSelectedItems());
                    if (this.registration.isPresent()) {
                        registrationBuilder.id(this.registration.get().getId());
                    }
                    Registration r=registrationBuilder.build();
                    Alert confirmPrice = new Alert(AlertType.INFORMATION, "Costo abbonamento"+" "+String.valueOf(new BigDecimal(r.getPrice()).setScale(2 , BigDecimal.ROUND_UP).doubleValue())+"€"+"\nConfermare?", ButtonType.YES,ButtonType.NO);
                    confirmPrice.showAndWait();
                    if(confirmPrice.getResult().equals(ButtonType.YES)) {
                        this.registrationRepo.add(r);
                    }
                    clearAll();
                }catch(DuplicateEntityException e) {
                        Alert al = new Alert(AlertType.WARNING, "Registrazione già eseguita", ButtonType.OK);
                        al.showAndWait();
                    }catch (InvalidValueException e) {
                        Alert alertValue = new Alert(AlertType.ERROR,e.getMessage(),ButtonType.OK);
                        alertValue.showAndWait();
                    }
            }
        }
    }

    private void clearAll() {
        this.txfDiscount.setText("");
        this.txfDuration.clear();
        this.dtpStartDay.setValue(null);
        this.cmbSubscription.setValue(null);
        this.lstAdditionalService.clear();
        this.lstAdditionalService.setItems(this.serviceRepo.getAll());
        this.cmbSubscription.setStyle("");
        this.txfDuration.setStyle("");
        this.dtpStartDay.setStyle("");
   }

    public boolean isFilledOut() {
        boolean tmp=false;
        String error="Alcuni campi non sono stati compilati\n";
        if (this.cmbSubscription.getValue()==null) {
            this.highlight(this.cmbSubscription);
            error+=" abbonamento \n";
            tmp=true;
        }
        if (this.txfDuration.getText().isEmpty()) {
           this.highlight(this.txfDuration);
            error+=" durata \n";
            tmp=true;
        }
        if (this.dtpStartDay.getValue()==null) {
            this.highlight(this.dtpStartDay);
            error+=" data\n";
            tmp=true;
        }
        if(tmp) {
            Alert alert=new Alert(AlertType.ERROR,error,ButtonType.OK);
            alert.showAndWait();
            return false;
        }else {
            return true;
        }

    }

    @Override
    public void onDisplay() {
        clearAll();
        this.lstAdditionalService.setItems(this.serviceRepo.getList());
        this.cmbSubscription.
            setItems(FXCollections.observableArrayList(this.subscriptionRepo.getItems().
                        stream().map(SubscriptionType::getName).
                        collect(Collectors.toList())));

        final Object customerObj = this.navService.getNavParams().get("customer");
        if (customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            this.customer = Optional.of(customer);
            this.lbCustomer.setText(customer.getFirstname()+ " "+customer.getLastname());
            this.lbBirthDate.setText(customer.getBirthdate().toString());
        }
        final Object registrationObj = this.navService.getNavParams().get("registration");
        if (registrationObj != null && Registration.class.isInstance(registrationObj)) {
            final Registration registration = Registration.class.cast(registrationObj);
            this.registration = Optional.of(registration);
            this.lbCustomer.setText(this.customerRepo.get(registration.getIDClient()).get().getFirstname()+ " "+this.customerRepo.get(registration.getIDClient()).get().getLastname());
            this.lbBirthDate.setText(this.customerRepo.get(registration.getIDClient()).get().getBirthdate().toString());
            this.txfDuration.setText(String.valueOf(registration.getDuration()));
            this.txfDiscount.setText(String.valueOf(registration.getDiscount()));
            this.cmbSubscription.setValue(registration.getType().getName());
            this.dtpStartDay.setValue(registration.getSigningDate());
            this.lstAdditionalService.setItems(this.serviceRepo.getAll());
            this.lstAdditionalService.setSelected(registration.getAdditionalService());
        }
        this.navService.getNavParams().set("customer", customer.get());
    }

}
