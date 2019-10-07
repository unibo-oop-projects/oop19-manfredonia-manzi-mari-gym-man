package gymman.ui.customers;

import java.util.Optional;

import gymman.common.DuplicateEntityException;
import gymman.customers.InvalidValueException;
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
import javafx.scene.control.TextFormatter;
import javafx.scene.control.Alert.AlertType;

public class CreateSubscriptionController implements Controller {

    private SubscriptionTypeRepository subscriptionRepo;
    private final NavigationService navService;
    private Optional<SubscriptionType> subscription = Optional.empty();

    public CreateSubscriptionController(
            SubscriptionTypeRepository subscriptionRepo,
            NavigationService navService
        ) {
            this.subscriptionRepo = subscriptionRepo;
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

    public void initialize() {
        this.txfUnitPrice.setTextFormatter(new TextFormatter<String>((TextFormatter.Change change)-> {
            String newText = change.getControlNewText();
            if(!newText.matches("^\\d{0,2}+[\\.]{0,1}\\d{0,2}$")) {
                return null;
            } else {
                return change;
            }
        }));
    }

    @FXML
    public void create() throws InvalidValueException {
    	this.txfUsername.setStyle("");
    	this.txaDescription.setStyle("");
    	this.txfUnitPrice.setStyle("");
        if (!this.isFilledOut()) {

    	}else {
    		Alert alert = new Alert(AlertType.CONFIRMATION, "Creare l'abbonamento?", ButtonType.YES,ButtonType.NO);
    		alert.showAndWait();
    		if(alert.getResult().equals(ButtonType.YES)) {
    		    try {
    		    SubscriptionType.SubscriptionTypeBuilder subscriptionBuilder = SubscriptionType.builder()
    			        .name(this.txfUsername.getText().trim().toLowerCase())
    			        .description(this.txaDescription.getText())
    			        .unitPrice(Double.valueOf(this.txfUnitPrice.getText()));
    		    if (this.subscription.isPresent()) {
    		        subscriptionBuilder.id(this.subscription.get().getId());
                }
                    this.subscriptionRepo.add(subscriptionBuilder.build());
                    clearAll();
                } catch (DuplicateEntityException e) {
                    Alert al = new Alert(AlertType.WARNING, "Abbonamento già presente", ButtonType.OK);
                    al.showAndWait();
                }catch (NumberFormatException e) {
                    Alert a = new Alert(AlertType.ERROR, "Inserito valore non valido nel campo prezzo", ButtonType.OK);
                    a.showAndWait();
                }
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
            Alert alert=new Alert(AlertType.ERROR,error,ButtonType.OK);
            alert.showAndWait();
            return false;
        }else {
            return true;
        }
    }

    public void highlight(Control cont) {
        cont.setStyle("-fx-border-color: red");
    }

    @Override
    public void onDisplay() {
        this.txfUsername.setStyle("");
        this.txaDescription.setStyle("");
        this.txfUnitPrice.setStyle("");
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
