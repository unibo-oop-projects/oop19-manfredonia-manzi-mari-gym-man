package gymman.ui.customers;

import java.math.BigDecimal;
import java.util.Optional;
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
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;

import static gymman.ui.FormHelper.*;

/**
 * The Class CreateRegistrationController.
 */
public final class CreateRegistrationController implements Controller {

    /** The customer repository. */
    private final CustomerRepository customerRepo;

    /** The subscription repository. */
    private final SubscriptionTypeRepository subscriptionRepo;

    /** The registration repository. */
    private final RegistrationRepository registrationRepo;

    /** The service repository. */
    private final AdditionalServiceRepository serviceRepo;

    /** The navigation service. */
    private final NavigationService navService;

    /** The customer. */
    private Optional<Customer> customer;

    /** The registration. */
    private Optional<Registration> registration = Optional.empty();

    /** The button create. */
    @FXML
    private Button btnCreate;

    /** The label for customer. */
    @FXML
    private Label lbCustomer;

    /** The label for birth date. */
    @FXML
    private Label lbBirthDate;

    /** The text field for duration. */
    @FXML
    private TextField txfDuration;

    /** The label for price. */
    @FXML
    private TextField labelForPrice;

    /** The txf discount. */
    @FXML
    private TextField txfDiscount;

    /** The dtp start day. */
    @FXML
    private DatePicker dtpStartDay;

    /** The cmb subscription. */
    @FXML
    private ComboBox<SubscriptionType> cmbSubscription;

    /** The lst additional service. */
    @FXML
    private SelectableList<AdditionalService> lstAdditionalService;


    /**
     * Instantiates a new creates the registration controller.
     *
     * @param customerRepo the customer repository
     * @param subscriptionRepo the subscription repository
     * @param registrationRepo the registration repository
     * @param serviceRepo the service repository
     * @param navService the navigation service
     */
    public CreateRegistrationController(
        final CustomerRepository customerRepo,
        final SubscriptionTypeRepository subscriptionRepo,
        final RegistrationRepository registrationRepo,
        final AdditionalServiceRepository serviceRepo,
        final NavigationService navService
    ) {
        this.customerRepo = customerRepo;
        this.subscriptionRepo = subscriptionRepo;
        this.registrationRepo = registrationRepo;
        this.serviceRepo = serviceRepo;
        this.navService = navService;
    }

    /**
     * Initialize.
     */
    public void initialize() {
        this.txfDuration.setTextFormatter(new TextFormatter<String>((TextFormatter.Change change) -> {
            final String newText = change.getControlNewText();
            if (newText.matches("[0-9]*") || newText.length() > 2) {
                return change;
            }

            return null;
        }));

        this.txfDiscount.setTextFormatter(new TextFormatter<String>((TextFormatter.Change change) -> {
            final String newText = change.getControlNewText();
            if (newText.matches("^\\d{0,2}+[\\.]{0,1}\\d{0,2}$")) {
                return change;
            }

            return null;
        }));
    }


    /**
     * Creates the.
     */
    public void create() {
        this.deselectAllfields();
        if (isBlank(this.txfDiscount)) {
            this.txfDiscount.setText("0");
        }
        final Alert alertConfirmation = new Alert(AlertType.CONFIRMATION, "confermare iscrizione", ButtonType.YES, ButtonType.NO);
        alertConfirmation.showAndWait();
        if (alertConfirmation.getResult().equals(ButtonType.YES)) {
            try {
                final Registration.RegistrationBuilder registrationBuilder = Registration.builder()
                        .type(this.cmbSubscription.getValue())
                        .idClient(customer.get().getId())
                        .signingDate(this.dtpStartDay.getValue())
                        .discount(Double.valueOf(getTextTrimmed(this.txfDiscount)))
                        .duration(Integer.valueOf(getTextTrimmed(this.txfDuration)))
                        .additionalService(this.lstAdditionalService.getSelectedItems());
                if (this.registration.isPresent()) {
                    registrationBuilder.id(this.registration.get().getId());
                }
                final Registration newRegistration = registrationBuilder.build();
                final Alert confirmPrice = new Alert(AlertType.INFORMATION, "Costo abbonamento" + " "
                                        + new BigDecimal(newRegistration.getPrice()).setScale(2, BigDecimal.ROUND_UP)
                                        .doubleValue() + "€" + "\nConfermare?", ButtonType.YES, ButtonType.NO);
                confirmPrice.showAndWait();
                if (confirmPrice.getResult().equals(ButtonType.YES)) {
                    this.registrationRepo.add(newRegistration);
                }
                this.clearForm();
                this.deselectAllfields();
                this.navService.back();
            } catch (DuplicateEntityException e) {
                new Alert(AlertType.WARNING, "Registrazione già eseguita", ButtonType.OK).showAndWait();
            } catch (InvalidValueException e) {
                new Alert(AlertType.ERROR, e.getMessage(), ButtonType.OK).showAndWait();
            }
        }
    }

    /**
     * Clear all.
     */
    private void clearForm() {
        this.txfDuration.clear();
        this.dtpStartDay.setValue(null);
        this.cmbSubscription.setValue(null);
        this.lstAdditionalService.clear();
        this.lstAdditionalService.setItems(this.serviceRepo.getAll());
   }

    /**
     * Deselect all fields.
     */
    private void deselectAllfields() {
        this.txfDiscount.setText("");
        this.txfDuration.setStyle("");
        this.dtpStartDay.setStyle("");
        this.cmbSubscription.setStyle("");
    }

    /**
     * Checks if is filled out.
     *
     * @return true, if is filled out
     */
    private boolean isFilledOut() {
        return !isBlank(this.txfDiscount)
                && !isBlank(this.txfDuration)
                && this.dtpStartDay.getValue() != null
                && this.cmbSubscription.getValue() != null;
    }

    /**
     * On text change.
     */
    @FXML
    private void onTextChange() {
        this.btnCreate.setDisable(!isFilledOut());
    }


    /**
     * Method to set the information of customer and information of registration to modify when this page is opened up.
     */
    @Override
    public void onDisplay() {
        this.registration = Optional.empty();
        this.clearForm();
        this.deselectAllfields();
        this.lstAdditionalService.setItems(this.serviceRepo.getList());
        this.cmbSubscription.
            setItems(FXCollections.observableArrayList(this.subscriptionRepo.getAll()));

        final Object customerObj = this.navService.getNavParams().get("customer");
        if (customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            this.customer = Optional.of(customer);
            this.lbCustomer.setText(customer.getFirstname() + " " + customer.getLastname());
            this.lbBirthDate.setText(customer.getBirthdate().toString());
        }

        final Object registrationObj = this.navService.getNavParams().get("registration");
        if (registrationObj != null && Registration.class.isInstance(registrationObj)) {
            final Registration registration = Registration.class.cast(registrationObj);
            this.registration = Optional.of(registration);
            this.lbCustomer.setText(this.customerRepo.get(registration.getIdClient()).get().getFirstname()
                    + " " + this.customerRepo.get(registration.getIdClient()).get().getLastname());
            this.lbBirthDate.setText(this.customerRepo.get(registration.getIdClient()).get().getBirthdate().toString());
            this.txfDuration.setText(String.valueOf(registration.getDuration()));
            this.txfDiscount.setText(String.valueOf(registration.getDiscount()));
            this.cmbSubscription.setValue(registration.getType());
            this.dtpStartDay.setValue(registration.getSigningDate());
            this.lstAdditionalService.setItems(this.serviceRepo.getAll());
            this.lstAdditionalService.setSelected(registration.getAdditionalService());
        }
        this.navService.getNavParams().set("customer", customer.get());
    }

}
