package gymman.ui.customers;

import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.customers.Customer;
import gymman.customers.CustomerRepository;
import gymman.customers.Registration;
import gymman.customers.RegistrationImpl;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionType;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.Controller;
import javafx.collections.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

public class CreateRegistrationController implements Controller {

    private CustomerRepository customerRepo;
    private SubscriptionTypeRepository subscriptionRepo;
    private RegistrationRepository registrationRepo;
    private java.util.Optional<Customer> cs;

    public CreateRegistrationController(
        CustomerRepository customerRepo,
        SubscriptionTypeRepository subscriptionRepo,
        RegistrationRepository registrationRepo
    ) {
        this.customerRepo = customerRepo;
        this.subscriptionRepo = subscriptionRepo;
        this.registrationRepo = registrationRepo;
    }


    @FXML
    private Button btnConferma;

    @FXML
    private Button btnSearch;

    @FXML
    private TextField labelForSearch;

    @FXML
    private TextField labelForDuration;

    @FXML
    private TextField labelForPrice;

    @FXML
    private TextField labelForUsername;

    @FXML
    private TextField labelForDiscount;

    @FXML
    private TextField labelForID;

    @FXML
    private DatePicker datePicker;

    @FXML
    private ComboBox<String> comboBoxSubscription;

    public void initialize() {
        this.comboBoxSubscription.
            setItems(FXCollections.observableArrayList(this.subscriptionRepo.getItems().
                        stream().map(SubscriptionType::getName).
                        collect(Collectors.toList())));
    }

    public void search() {
        if(this.labelForSearch.getText().isEmpty()) {
            Alert alert=new Alert(AlertType.WARNING,"Inserire username",ButtonType.OK);
            alert.showAndWait();
        }
        else {
            cs=customerRepo.getByUsername(this.labelForSearch.getText());
            if (cs.isPresent()) {
               this.labelForUsername.setText(cs.get().getUsername());
               this.labelForID.setText(cs.get().getId());
            }else {
                Alert alert=new Alert(AlertType.WARNING,"Nessuna corrispondenza",ButtonType.OK);
                alert.showAndWait();
            }
        }

    }

    public void create() throws DuplicateEntityException{
        if (!this.checkValue(this.labelForDuration.getText()) || !this.checkValue(this.labelForDiscount.getText())) {
            Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido", ButtonType.OK);
            alert.showAndWait();
        }else if(!this.isFilledOut()) {

        } else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "confermare iscrizione", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult().equals(ButtonType.YES)) {
                Registration re=new RegistrationImpl(cs.get().getUsername(),
                        cs.get().getId(), subscriptionRepo.getByName(this.comboBoxSubscription.getValue()).get(),
                        this.datePicker.getValue(),Integer.valueOf(this.labelForDuration.getText()),Double.valueOf(this.labelForDiscount.getText()));
                Alert confirmPrice = new Alert(AlertType.INFORMATION, "Costo abbonamento"+" "+String.valueOf(re.getPrice())+"€"+"\nConfermare?", ButtonType.YES,ButtonType.NO);
                confirmPrice.showAndWait();
                if(confirmPrice.getResult().equals(ButtonType.YES)) {
                    this.registrationRepo.add(re);
                }
                clearAll();
            }
        }
    }

    private void clearAll() {
        this.labelForID.clear();
        this.labelForUsername.clear();
        this.labelForDiscount.clear();
        this.labelForDuration.clear();
        this.datePicker.setValue(null);
        this.labelForSearch.clear();

    }

    public boolean isFilledOut() {
        String error="Alcuni campi non sono stati compilati\n";
        if (cs==null) {
            error+=" cliente \n";
        }
        if (this.comboBoxSubscription.getValue()==null) {
            error+=" abbonamento \n";
        }
        if (this.labelForDuration.getText().isEmpty()) {
            error+=" durata \n";
        }
        if (this.datePicker.getValue()==null) {
            error+=" data\n";
        }
        if(error!="Alcuni campi non sono stati compilati\n") {
            Alert alert=new Alert(AlertType.WARNING,error,ButtonType.OK);
            alert.showAndWait();
            return false;
        }else {
            return true;
        }

    }

    public boolean checkValue(String text) {
         return text.matches("[0-9]{1,3}");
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