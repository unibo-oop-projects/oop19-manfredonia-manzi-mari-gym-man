package gymman.ui.customers;

import java.util.Optional;

import gymman.common.DuplicateEntityException;
import gymman.customers.Customer;
import gymman.customers.CustomerRepository;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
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
    private final NavigationService navService;
    private Optional<Customer> customer = Optional.empty();

    private Alert alertDuplicateCustomer = new Alert(AlertType.WARNING, "A customer with the same name already exists.");

    public CreateCustomerController(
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
    private TextField txfUsername;

    @FXML
    private DatePicker dtpBirthdate;

    @FXML
    private Button btnCreate;

    @FXML
    public void create() {
        this.txfFirstName.setStyle("");
        this.txfLastName.setStyle("");
        this.txfFiscalCode.setStyle("");
        this.dtpBirthdate.setStyle("");
        this.txfEmail.setStyle("");
        this.txfTelephoneNumber.setStyle("");
        if(!this.isFilledOut()) {

        }
        else if(this.checkName(this.txfFirstName.getText())
                && this.checkName(this.txfLastName.getText())
                && this.dtpBirthdate!=null
                && this.checkFiscalCode()
                && this.checkEmail()
                && this.checkTelephoneNumber()) {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Creare il cliente?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
                Customer.CustomerBuilder customerBuilder = Customer.builder()
                            .firstname(this.txfFirstName.getText())
                            .lastname(this.txfLastName.getText())
                            .fiscalCode(this.txfFiscalCode.getText())
                            .birthdate(this.dtpBirthdate.getValue())
                            .email(this.txfEmail.getText())
                            .telephoneNumber(this.txfTelephoneNumber.getText())
                            .username(this.txfUsername.getText());

                if (this.customer.isPresent()) {
                    customerBuilder.id(this.customer.get().getId());
                }
                try {
                    this.customerRepo.add(customerBuilder.build());
                } catch (DuplicateEntityException e) {
                    this.alertDuplicateCustomer.showAndWait();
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
            error+=" nome\n";
            check=true;
        }
        if (this.txfLastName.getText().isEmpty()) {
            this.highlight(this.txfLastName);
            error+=" cognome\n";
            check=true;
        }
        if (this.dtpBirthdate.getValue()==null) {
            this.highlight(this.dtpBirthdate);
            error+=" data di nascita\n";
            check=true;
        }
        if (this.txfFiscalCode.getText().isEmpty()) {
            this.highlight(this.txfFiscalCode);
            error+=" codice fiscale\n";
            check=true;
        }
        if (this.txfEmail.getText().isEmpty()) {
            this.highlight(this.txfEmail);
            error+=" email \n";
            check=true;
        }
        if (this.txfTelephoneNumber.getText().isEmpty()) {
            this.highlight(this.txfTelephoneNumber);
            error+=" numero di telefono\n";
            check=true;
        }
        if (this.txfUsername.getText().isEmpty()) {
            this.highlight(this.txfUsername);
            error+=" nome utente\n";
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

    public void highlight(Control cont) {
        cont.setStyle("-fx-border-color: red");

    }

    public void clearAll() {
        this.txfFirstName.clear();
        this.txfLastName.clear();
        this.dtpBirthdate.setValue(null);
        this.txfEmail.clear();
        this.txfFiscalCode.clear();
        this.txfTelephoneNumber.clear();
        this.txfUsername.clear();
    }

    @Override
    public void onDisplay() {
        this.clearAll();
        final Object customerObj = this.navService.getNavParams().get("customer");
        if (customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            this.customer = Optional.of(customer);
            this.txfFirstName.setText(customer.getFirstname());
            this.txfLastName.setText(customer.getLastname());
            this.txfFiscalCode.setText(customer.getFiscalCode());
            this.txfEmail.setText(customer.getEmail());
            this.txfTelephoneNumber.setText(customer.getTelephoneNumber());
            this.dtpBirthdate.setValue(customer.getBirthdate());
        }
    }

}
