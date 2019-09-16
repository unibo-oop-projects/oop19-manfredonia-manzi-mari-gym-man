package gymman.ui.customers;

import java.util.Optional;

import gymman.common.DuplicateEntityException;
import gymman.customers.Customer;
import gymman.customers.CustomerImpl;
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
    private Optional<String> id = Optional.empty();

    private Alert alertDuplicateCustomer = new Alert(AlertType.WARNING, "A role with the same name already exists.");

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
                CustomerImpl.Builder customerBuilder = new CustomerImpl.Builder(this.txfFirstName.getText(),this.txfLastName.getText())
                            .fiscalCode(this.txfFiscalCode.getText())
                            .birthday(this.dtpBirthday.getValue())
                            .email(this.txfEmail.getText())
                            .telephoneNumber(this.txfTelephoneNumber.getText())
                            .username(this.txfUsername.getText());

                if (this.customer.isPresent()) {
                    customerBuilder.withId(this.customer.get().getId());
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
        this.clearAll();
        final Object customerObj = this.navService.getNavParams().get("customer");
        if (customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            this.customer = Optional.of(customer);
            System.out.println(customer.getId());
            this.txfFirstName.setText(customer.getFirstName());
            this.txfLastName.setText(customer.getLastName());
            this.txfFiscalCode.setText(customer.getFiscalCode());
            this.txfEmail.setText(customer.getEmail());
            this.txfTelephoneNumber.setText(customer.getTelephoneNumber());
            this.dtpBirthday.setValue(customer.getBirthday());
        }
    }

}
