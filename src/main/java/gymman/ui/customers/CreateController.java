package gymman.ui.customers;

import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.customers.CustomerImpl;
import gymman.customers.CustomerRepositoryImpl;
import gymman.customers.RegistrationImpl;
import gymman.customers.RegistrationRepositoryImpl;
import gymman.customers.SubscriptionTypeImpl;
import gymman.customers.SubscriptionTypeRepositoryImpl;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class CreateController  {

    private CustomerRepositoryImpl customerRepo;
    private SubscriptionTypeRepositoryImpl subscriptionRepo;
    private RegistrationRepositoryImpl registrationRepo;
    private java.util.Optional<CustomerImpl> cs;

    public CreateController(
        CustomerRepositoryImpl customerRepo,
        SubscriptionTypeRepositoryImpl subscriptionRepo,
        RegistrationRepositoryImpl registrationRepo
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
                        stream().map(SubscriptionTypeImpl::getName).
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
            if(alert.getResult()==ButtonType.YES) {
                RegistrationImpl re=new RegistrationImpl(cs.get().getUsername(),
                        cs.get().getId(), subscriptionRepo.getByName(this.comboBoxSubscription.getValue()).get(),
                        this.datePicker.getValue(),Integer.valueOf(this.labelForDuration.getText()),Double.valueOf(this.labelForDiscount.getText()));
                this.registrationRepo.add(re);
                this.labelForPrice.setText(String.valueOf(re.getPrice()));
            }
        }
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
}