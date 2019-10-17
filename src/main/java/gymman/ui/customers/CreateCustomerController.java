package gymman.ui.customers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

import gymman.common.DuplicateEntityException;
import gymman.customers.Customer;
import gymman.customers.Customer.Gender;
import gymman.customers.CustomerRepository;
import gymman.customers.InvalidValueException;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import static gymman.ui.FormHelper.*;

// TODO: Auto-generated Javadoc
/**
 * The Class CreateCustomerController.
 */
public class CreateCustomerController implements Controller {

    /** The customer repo. */
    private final CustomerRepository customerRepo;

    /** The nav service. */
    private final NavigationService navService;

    /** The customer. */
    private Optional<Customer> customer = Optional.empty();

    /** The check functions. */
    private final Map<String, Function<String, Boolean>> checkFunctions = new HashMap<>();

    /** The txf first name. */
    @FXML
    private TextField txfFirstName;

    /** The txf last name. */
    @FXML
    private TextField txfLastName;

    /** The txf fiscal code. */

    @FXML
    private ComboBox<String> cmbGender;

    @FXML
    private TextField txfFiscalCode;

    /** The txf email. */
    @FXML
    private TextField txfEmail;

    /** The txf telephone number. */
    @FXML
    private TextField txfTelephoneNumber;

    /** The txf username. */
    @FXML
    private TextField txfUsername;

    /** The form. */
    @FXML
    private Pane form;

    /** The txf birthdate. */
    @FXML
    private TextField txfBirthdate;

    /** The btn create. */
    @FXML
    private Button btnCreate;

    /**
     * Instantiates a new creates the customer controller.
     *
     * @param customerRepo the customer repo
     * @param navService the nav service
     */
    public CreateCustomerController(
            final CustomerRepository customerRepo,
            final NavigationService navService
        ) {
            this.customerRepo = customerRepo;
            this.navService = navService;

            this.checkFunctions.put("txfFirstName", Customer::isNameValid);
            this.checkFunctions.put("txfLastName", Customer::isNameValid);
            this.checkFunctions.put("txfUsername", Customer::isNameValid);
            this.checkFunctions.put("txfFiscalCode", Customer::isFiscalcodeValid);
            this.checkFunctions.put("txfEmail", Customer::isEmailValid);
            this.checkFunctions.put("txfTelephoneNumber", Customer::isTelephoneNumberValid);
            this.checkFunctions.put("txfBirthdate", Customer::isBirthdateValid);
        }

    public void initialize() {

    }

    /**
     * Creates the.
     */
    @FXML
    public void create() {
        final Alert alertConfirmation = new Alert(AlertType.CONFIRMATION, "Creare il cliente?", ButtonType.YES, ButtonType.NO);
        alertConfirmation.showAndWait();
        if (alertConfirmation.getResult().equals(ButtonType.YES)) {
            try {
                final Customer.CustomerBuilder customerBuilder = Customer.builder()
                        .firstname(getTextTrimmed(this.txfFirstName).toLowerCase())
                        .lastname(getTextTrimmed(this.txfLastName).toLowerCase())
                        .gender(Gender.valueOf(this.cmbGender.getValue()))
                        .fiscalCode(getTextTrimmed(this.txfFiscalCode).toUpperCase())
                        .birthdate(LocalDate.parse(getTextTrimmed(this.txfBirthdate), DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                        .email(getTextTrimmed(this.txfEmail).toLowerCase())
                        .telephoneNumber(getTextTrimmed(this.txfTelephoneNumber))
                        .username(getTextTrimmed(this.txfUsername));
            if (this.customer.isPresent()) {
                customerBuilder.id(this.customer.get().getId());
                customer = Optional.empty();
            }
                this.customerRepo.add(customerBuilder.build());
                clearForm();
                this.navService.back();
            }
            catch (InvalidValueException e) {
                new Alert(AlertType.ERROR, e.getMessage(), ButtonType.OK).showAndWait();
            }
            catch (DateTimeParseException e) {
                new Alert(AlertType.ERROR, "Inserito valore non valido nel campo data di nascita", ButtonType.OK).showAndWait();
            }
            catch (DuplicateEntityException e) {
                new Alert(AlertType.WARNING, "Cliente già presente").showAndWait();
            }
        }
    }

    /**
     * Clean all fields.
     */
    private void clearForm() {
        this.txfFirstName.clear();
        this.txfLastName.clear();
        this.txfBirthdate.clear();
        this.txfEmail.clear();
        this.txfFiscalCode.clear();
        this.txfTelephoneNumber.clear();
        this.txfUsername.clear();
        this.cmbGender.setValue(null);
    }

    /**
     * Deselect allfields.
     */
    private void deselectAllfields() {
        this.txfFirstName.setStyle("");
        this.txfLastName.setStyle("");
        this.txfFiscalCode.setStyle("");
        this.txfBirthdate.setStyle("");
        this.txfEmail.setStyle("");
        this.txfTelephoneNumber.setStyle("");
        this.txfUsername.setStyle("");
    }

    @FXML
    private void onComboBoxChange() {
        this.btnCreate.setDisable(!isFilledOut(this.form) || this.cmbGender.getValue() == null);
    }

    /**
     * On text change.
     *
     * @param event the event
     */
    @FXML
    private void onTextChange(final KeyEvent event) {
        this.btnCreate.setDisable(!isFilledOut(this.form) || this.cmbGender.getValue() == null);
        final TextField field = TextField.class.cast(event.getSource());
        final boolean res = this.checkFunctions.get(field.getId()).apply(field.getText());
        if (res) {
            field.setStyle("");
        } else {
            highlightWrongField(field);
        }
    }

    /**
     * On display.
     */
    @Override
    public void onDisplay() {
        this.btnCreate.setDisable(true);
        this.deselectAllfields();
        this.clearForm();
        this.cmbGender.setItems(FXCollections.observableArrayList(Gender.M.toString(), Gender.F.toString()));
        final Object customerObj = this.navService.getNavParams().get("customer");
        if (customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            this.customer = Optional.of(customer);
            this.txfFirstName.setText(customer.getFirstname());
            this.txfLastName.setText(customer.getLastname());
            this.cmbGender.setValue(customer.getGender().toString());
            this.txfFiscalCode.setText(customer.getFiscalCode());
            this.txfEmail.setText(customer.getEmail());
            this.txfTelephoneNumber.setText(customer.getTelephoneNumber());
            this.txfUsername.setText(customer.getUsername());
            this.txfBirthdate.setText(customer.getBirthdate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        }
    }

}
