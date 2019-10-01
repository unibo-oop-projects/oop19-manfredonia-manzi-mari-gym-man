package gymman.ui.customers;

import java.util.Optional;

import gymman.common.DuplicateEntityException;
import gymman.customers.CustomerRepository;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionType;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Control;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class CreateSubscriptionController implements Controller {

	private CustomerRepository customerRepo;
    private SubscriptionTypeRepository subscriptionRepo;
    private RegistrationRepository registrationRepo;
    private final NavigationService navService;
    private Optional<SubscriptionType> subscription = Optional.empty();

    public CreateSubscriptionController(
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
    private TextField txfUsername;

    @FXML
    private TextArea txaDescription;

    @FXML
    private TextField txfUnitPrice;

    @FXML
    private Button btnCreate;

    @FXML
    public void create() {
    	this.txfUsername.setStyle("");
    	this.txaDescription.setStyle("");
    	this.txfUnitPrice.setStyle("");

    	this.txfUnitPrice.setText(this.txfUnitPrice.getText().trim());

        if (!this.isFilledOut()) {

    	}else if (!this.checkPrice(this.txfUnitPrice.getText())) {
            this.highlight(this.txfUnitPrice);
    	    Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido nel campo prezzo", ButtonType.OK);
            alert.showAndWait();
    	}else {
    		Alert alert = new Alert(AlertType.CONFIRMATION, "Creare l'abbonamento?", ButtonType.YES,ButtonType.NO);
    		alert.showAndWait();
    		if(alert.getResult()==ButtonType.YES) {
    		    SubscriptionType.SubscriptionTypeBuilder subscriptionBuilder = SubscriptionType.builder()
    			        .name(this.txfUsername.getText())
    			        .description(this.txaDescription.getText())
    			        .unitPrice(Double.valueOf(this.txfUnitPrice.getText()));
    		    if (this.subscription.isPresent()) {
    		        subscriptionBuilder.id(this.subscription.get().getId());
                }
    			try {
                    this.subscriptionRepo.add(subscriptionBuilder.build());
                } catch (DuplicateEntityException e) {
                    Alert al = new Alert(AlertType.WARNING, "Abbonamento già presente", ButtonType.OK);
                    al.showAndWait();
                }
    			clearAll();
        	}
        }
    }

    public void clearAll() {
        this.txfUsername.clear();
        this.txaDescription.clear();
        this.txfUnitPrice.clear();
    }

    public boolean isFilledOut() {
    	boolean check=false;
        String error="I seguenti campi non sono stati compilati\n";
        if (this.txfUsername.getText().isEmpty()) {
            this.highlight(this.txfUsername);
            error+=" nome \n";
            check=true;
        }
        if (this.txaDescription.getText().isEmpty()) {
            this.highlight(this.txaDescription);
            error+=" descrizione \n";
            check=true;
        }
        if (this.txfUnitPrice.getText().isEmpty()) {
            this.highlight(this.txfUnitPrice);
            error+=" prezzo\n";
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

    public boolean checkPrice(String text) {
        return text.trim().matches("^\\d+[\\.,]{0,1}\\d{0,2}$");
   }

    @Override
    public void onDisplay() {
        final Object subscriptionObj = this.navService.getNavParams().get("subscription");
        if (subscriptionObj != null && SubscriptionType.class.isInstance(subscriptionObj)) {
            final SubscriptionType subscription = SubscriptionType.class.cast(subscriptionObj);
            this.subscription = Optional.of(subscription);
            this.txfUsername.setText(subscription.getName());
            this.txaDescription.setText(subscription.getDescription());
            this.txfUnitPrice.setText(String.valueOf(subscription.getUnitPrice()));
        }
    }
}
