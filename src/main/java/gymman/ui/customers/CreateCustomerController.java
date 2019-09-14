package gymman.ui.customers;

import gymman.common.DuplicateEntityException;
import gymman.customers.Customer;
import gymman.customers.CustomerImpl;
import gymman.customers.CustomerRepository;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.Controller;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Control;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class CreateCustomerController implements Controller {

    private CustomerRepository customerRepo;
    private SubscriptionTypeRepository subscriptionRepo;
    private RegistrationRepository registrationRepo;

    public CreateCustomerController(
            CustomerRepository customerRepo,
            SubscriptionTypeRepository subscriptionRepo,
            RegistrationRepository registrationRepo
        ) {
            this.customerRepo = customerRepo;
            this.subscriptionRepo = subscriptionRepo;
            this.registrationRepo = registrationRepo;
        }

    @FXML
    private TextField txfFirstName;

    @FXML
    private TextField txfLastName;

    @FXML
    private TextField txfFiscalCode;

    @FXML
    private TextField txfEmail;

    @FXML
    private TextField txfTelephoneNumber;

    @FXML
    private DatePicker dtpBirthday;

    @FXML
    private Button btnCreate;

    @FXML
    public void create() {
        this.txfFirstName.setStyle("");
        this.txfLastName.setStyle("");
        this.txfFiscalCode.setStyle("");
        this.dtpBirthday.setStyle("");
        this.txfEmail.setStyle("");
        this.txfTelephoneNumber.setStyle("");
        if(!this.isFilledOut()) {

        }
        else if(this.checkName(this.txfFirstName.getText())
                && this.checkName(this.txfLastName.getText())
                && this.dtpBirthday!=null
                && this.checkFiscalCode()
                && this.checkEmail()
                && this.checkTelephoneNumber()) {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Creare il cliente?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
                Customer customer = new CustomerImpl(this.txfFirstName.getText()+this.txfLastName.getText(),this.txfFirstName.getText(),
                                                    this.txfLastName.getText(),
                                                    this.txfFiscalCode.getText(),
                                                    this.dtpBirthday.getValue(),
                                                    this.txfEmail.getText(),
                                                    this.txfTelephoneNumber.getText());
                try {
                    this.customerRepo.add(customer);
                } catch (DuplicateEntityException e) {
                    Alert al = new Alert(AlertType.WARNING, "Cliente con codice fiscale "+this.txfFiscalCode.getText()+" risulta già iscritto", ButtonType.OK);
                    al.showAndWait();
                }
                clearAll();
            }
        }
    }

    //to check first name and last name that can only match with characters
    public boolean checkName(String s) {
        if(!s.matches("[a-z]{2,}")) {
            Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido nel campo Name", ButtonType.OK);
            alert.showAndWait();
            return false;
        }
        return true;
    }

    public boolean checkFiscalCode() {
        if (!this.txfFiscalCode.getText().matches("[a-zA-Z]{6}\\d\\d[a-zA-Z]\\d\\d[a-zA-Z]\\d\\d\\d[a-zA-Z]")) {
            Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido nel campo codice fiscale", ButtonType.OK);
            alert.showAndWait();
            return false;
        }
        return true;
    }

    public boolean checkEmail() {
        if(!this.txfEmail.getText().matches("[a-zA-Z0-9._%-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,4}")) {
            Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido nel campo email", ButtonType.OK);
            alert.showAndWait();
            return false;
        }
        return true;
    }

    public boolean checkTelephoneNumber() {
        if (!this.txfTelephoneNumber.getText().matches("[0-9]{10}")) {
            Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido nel campo numero di telefono", ButtonType.OK);
            alert.showAndWait();
            return false;
        }
        return true;
    }

    public boolean isFilledOut() {
        boolean check=false;
        String error="I seguenti campi non sono stati compilati\n";
        if (this.txfFirstName.getText().isEmpty()) {
            this.highlight(this.txfFirstName);
            error+=" firstname \n";
            check=true;
        }
        if (this.txfLastName.getText().isEmpty()) {
            this.highlight(this.txfLastName);
            error+=" lastname \n";
            check=true;
        }
        if (this.dtpBirthday.getValue()==null) {
            this.highlight(this.dtpBirthday);
            error+=" birthday\n";
            check=true;
        }
        if (this.txfFiscalCode.getText().isEmpty()) {
            this.highlight(this.txfFiscalCode);
            error+=" fiscal code\n";
            check=true;
        }
        if (this.txfEmail.getText().isEmpty()) {
            this.highlight(this.txfEmail);
            error+=" email \n";
            check=true;
        }
        if (this.txfTelephoneNumber.getText().isEmpty()) {
            this.highlight(this.txfTelephoneNumber);
            error+=" telephone number\n";
            check=true;
        }
        if(check) {
            Alert alert=new Alert(AlertType.WARNING,error,ButtonType.OK);
            alert.showAndWait();
            return false;
        }else {
            return true;
        }
    }

    private void highlight(Control cont) {
        cont.setStyle("-fx-border-color: red");

    }

    @Override
    public void onInit() {

    }

    public void clearAll() {
        this.txfFirstName.clear();
        this.txfLastName.clear();
        this.dtpBirthday.setValue(null);
        this.txfEmail.clear();
        this.txfFiscalCode.clear();
        this.txfTelephoneNumber.clear();
    }

    @Override
    public void onDisplay() {
    }

}
