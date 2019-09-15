package gymman.ui.customers;

import java.time.LocalDate;
import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.customers.AdditionalService;
import gymman.customers.AdditionalServiceRepository;
import gymman.customers.Customer;
import gymman.customers.CustomerRepository;
import gymman.customers.Registration;
import gymman.customers.RegistrationImpl;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionType;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.Controller;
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
    private java.util.Optional<Customer> cs;

    public CreateRegistrationController(
        CustomerRepository customerRepo,
        SubscriptionTypeRepository subscriptionRepo,
        RegistrationRepository registrationRepo,
        AdditionalServiceRepository serviceRepo
    ) {
        this.customerRepo = customerRepo;
        this.subscriptionRepo = subscriptionRepo;
        this.registrationRepo = registrationRepo;
        this.serviceRepo = serviceRepo;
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
    @FXML
    private SelectableList<AdditionalService> lstAdditionalService;

    public void initialize() {
      this.lstAdditionalService.setItems(this.serviceRepo.getList());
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
            cs=customerRepo.getByUserName(this.labelForSearch.getText());
            if (cs.isPresent()) {
               this.labelForUsername.setText(cs.get().getUserName());
               this.labelForID.setText(cs.get().getId());
            }else {
                Alert alert=new Alert(AlertType.WARNING,"Nessuna corrispondenza",ButtonType.OK);
                alert.showAndWait();
            }
        }

    }

    public void highlight(Control cont) {
        cont.setStyle("-fx-border-color: red");
    }

    public void create(){
        this.comboBoxSubscription.setStyle("");
        this.labelForDuration.setStyle("");
        this.datePicker.setStyle("");
        this.labelForID.setStyle("");
        this.labelForSearch.setStyle("");
        if (!this.isFilledOut()) {

        }else if(!this.checkValue(this.labelForDuration.getText())) {
            this.highlight(this.labelForDuration);
            Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido nel campo durata", ButtonType.OK);
            alert.showAndWait();
        }else if(!this.checkValue(this.labelForDiscount.getText())) {
            this.highlight(this.labelForDiscount);
            Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido nel campo sconto", ButtonType.OK);
            alert.showAndWait();
        }else if(this.datePicker.getValue().isBefore(LocalDate.now())) {
            this.highlight(this.labelForDiscount);
            Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido nel campo giorno di inizio", ButtonType.OK);
            alert.showAndWait();
        }else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "confermare iscrizione", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult().equals(ButtonType.YES)) {
                Registration re=new RegistrationImpl(cs.get().getUserName(),
                        cs.get().getId(), subscriptionRepo.getByName(this.comboBoxSubscription.getValue()).get(),
                        this.datePicker.getValue(),Integer.valueOf(this.labelForDuration.getText()),Double.valueOf(this.labelForDiscount.getText()),this.lstAdditionalService.getSelectedItems());
                Alert confirmPrice = new Alert(AlertType.INFORMATION, "Costo abbonamento"+" "+String.valueOf(re.getPrice())+"€"+"\nConfermare?", ButtonType.YES,ButtonType.NO);
                confirmPrice.showAndWait();
                if(confirmPrice.getResult().equals(ButtonType.YES)) {
                    try {
                        this.registrationRepo.add(re);
                    } catch (DuplicateEntityException e) {
                        Alert al = new Alert(AlertType.WARNING, "Registrazione già eseguita", ButtonType.OK);
                        al.showAndWait();

                    }
                }
                clearAll();
            }
        }
    }

    private void clearAll() {
        this.labelForID.clear();
        this.labelForUsername.clear();
        this.labelForDiscount.setText("0");
        this.labelForDuration.clear();
        this.datePicker.setValue(null);
        this.labelForSearch.clear();
        this.comboBoxSubscription.setValue(null);

    }

    public boolean isFilledOut() {
        boolean tmp=false;
        String error="Alcuni campi non sono stati compilati\n";
        if (cs==null) {
            this.highlight(this.labelForID);
            this.highlight(this.labelForSearch);
            error+=" cliente \n";
            tmp=true;
        }
        if (this.comboBoxSubscription.getValue()==null) {
            this.highlight(this.comboBoxSubscription);
            error+=" abbonamento \n";
            tmp=true;
        }
        if (this.labelForDuration.getText().isEmpty()) {
           this.highlight(this.labelForDuration);
            error+=" durata \n";
            tmp=true;
        }
        if (this.datePicker.getValue()==null) {
            this.highlight(this.datePicker);
            error+=" data\n";
            tmp=true;
        }
        if(tmp) {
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

    }

    @Override
    public void onDisplay() {

    }
}