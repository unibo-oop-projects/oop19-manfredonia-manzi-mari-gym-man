package gymman.ui.customers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;

import gymman.common.DuplicateEntityException;
import gymman.customers.Customer;
import gymman.customers.CustomerRepository;
import gymman.customers.InvalidValueException;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Control;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class CreateCustomerController implements Controller {

    private CustomerRepository customerRepo;
    private final NavigationService navService;
    private Optional<Customer> customer = Optional.empty();

    private Alert alertDuplicateCustomer = new Alert(AlertType.WARNING, "A customer with the same name already exists.");

    public CreateCustomerController(
            CustomerRepository customerRepo,
            NavigationService navService
        ) {
            this.customerRepo = customerRepo;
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
    private TextField txfBirthdate;

    @FXML
    private Button btnCreate;

    @FXML
    public void create() {
        this.deselectAllfields();
        if(!this.isFilledOut()) {
        }
        else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Creare il cliente?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult().equals(ButtonType.YES)) {
                try {
                    Customer.CustomerBuilder customerBuilder = Customer.builder()
                            .firstname(this.txfFirstName.getText().trim().toLowerCase())
                            .lastname(this.txfLastName.getText().trim().toLowerCase())
                            .fiscalCode(this.txfFiscalCode.getText().trim().toUpperCase())
                            .birthdate(LocalDate.parse(this.txfBirthdate.getText().trim(),DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                            .email(this.txfEmail.getText().toLowerCase())
                            .telephoneNumber(this.txfTelephoneNumber.getText())
                            .username(this.txfUsername.getText());

                if (this.customer.isPresent()) {
                    customerBuilder.id(this.customer.get().getId());
                }
                    this.customerRepo.add(customerBuilder.build());
                    cleanAllFields();
                    this.navService.back();
                }
                catch (InvalidValueException e) {
                    Alert a = new Alert(AlertType.ERROR, e.getMessage(), ButtonType.OK);
                    a.showAndWait();
                }
                catch(DateTimeParseException e) {
                    Alert a = new Alert(AlertType.ERROR, "Inserito valore non valido nel campo data di nascita", ButtonType.OK);
                    a.showAndWait();
                }
                catch (DuplicateEntityException e) {
                    this.alertDuplicateCustomer.showAndWait();
                }

            }
        }
    }

        private boolean isFilledOut() {
        boolean check=false;
        String error="I seguenti campi non sono stati compilati\n";
        if (this.txfFirstName.getText().isEmpty()) {
            this.highlightWrongField(this.txfFirstName);
            error+=" nome\n";
            check=true;
        }
        if (this.txfLastName.getText().isEmpty()) {
            this.highlightWrongField(this.txfLastName);
            error+=" cognome\n";
            check=true;
        }
        if (this.txfBirthdate.getText().isEmpty()) {
            this.highlightWrongField(this.txfBirthdate);
            error+=" data di nascita\n";
            check=true;
        }
        if (this.txfFiscalCode.getText().isEmpty()) {
            this.highlightWrongField(this.txfFiscalCode);
            error+=" codice fiscale\n";
            check=true;
        }
        if (this.txfEmail.getText().isEmpty()) {
            this.highlightWrongField(this.txfEmail);
            error+=" email \n";
            check=true;
        }
        if (this.txfTelephoneNumber.getText().isEmpty()) {
            this.highlightWrongField(this.txfTelephoneNumber);
            error+=" numero di telefono\n";
            check=true;
        }
        if (this.txfUsername.getText().isEmpty()) {
            this.highlightWrongField(this.txfUsername);
            error+=" nome utente\n";
            check=true;
        }
        if(check) {
            Alert alert=new Alert(AlertType.ERROR,error,ButtonType.OK);
            alert.showAndWait();
            return false;
        }else {
            return true;
        }
    }

    public void highlightWrongField(Control cont) {
        cont.setStyle("-fx-border-color: red");

    }

    private void cleanAllFields() {
        this.txfFirstName.clear();
        this.txfLastName.clear();
        this.txfBirthdate.clear();
        this.txfEmail.clear();
        this.txfFiscalCode.clear();
        this.txfTelephoneNumber.clear();
        this.txfUsername.clear();
    }

    private void deselectAllfields() {
        this.txfFirstName.setStyle("");
        this.txfLastName.setStyle("");
        this.txfFiscalCode.setStyle("");
        this.txfBirthdate.setStyle("");
        this.txfEmail.setStyle("");
        this.txfTelephoneNumber.setStyle("");
        this.txfUsername.setStyle("");
    }

    @Override
    public void onDisplay() {
        this.deselectAllfields();
        this.cleanAllFields();
        final Object customerObj = this.navService.getNavParams().get("customer");
        if (customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            this.customer = Optional.of(customer);
            this.txfFirstName.setText(customer.getFirstname());
            this.txfLastName.setText(customer.getLastname());
            this.txfFiscalCode.setText(customer.getFiscalCode());
            this.txfEmail.setText(customer.getEmail());
            this.txfTelephoneNumber.setText(customer.getTelephoneNumber());
            this.txfUsername.setText(customer.getUsername());
            this.txfBirthdate.setText(customer.getBirthdate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        }
    }

}
