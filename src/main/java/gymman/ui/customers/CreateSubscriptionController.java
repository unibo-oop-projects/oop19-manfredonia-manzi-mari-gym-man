package gymman.ui.customers;

import gymman.common.DuplicateEntityException;
import gymman.customers.CustomerRepository;
import gymman.customers.RegistrationRepository;
import gymman.customers.SubscriptionType;
import gymman.customers.SubscriptionTypeImpl;
import gymman.customers.SubscriptionTypeRepository;
import gymman.ui.Controller;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class CreateSubscriptionController implements Controller {

	private CustomerRepository customerRepo;
    private SubscriptionTypeRepository subscriptionRepo;
    private RegistrationRepository registrationRepo;

    public CreateSubscriptionController(
            CustomerRepository customerRepo,
            SubscriptionTypeRepository subscriptionRepo,
            RegistrationRepository registrationRepo
        ) {
            this.customerRepo = customerRepo;
            this.subscriptionRepo = subscriptionRepo;
            this.registrationRepo = registrationRepo;
        }

    @FXML
    private TextField txfUsername;

    @FXML
    private TextField txfDescription;

    @FXML
    private TextField txfUnitPrice;

    @FXML
    private Button btnCreate;


    public String getUsername() {
    	return this.txfUsername.getText();
    }

    public String getDescription() {
    	return this.txfDescription.getText();
    }

    public String getUnitPrice() {
    	return this.txfUnitPrice.getText();
    }

    public void create() throws DuplicateEntityException {
    	if (!this.checkValue(this.getUnitPrice())) {
    		Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido", ButtonType.OK);
            alert.showAndWait();
    	}else if(!this.isFilledOut()) {

    	}else {
    		Alert alert = new Alert(AlertType.CONFIRMATION, "Creare l'abbonamento?", ButtonType.YES,ButtonType.NO);
    		alert.showAndWait();
    		if(alert.getResult()==ButtonType.YES) {
    			SubscriptionType subscription = new SubscriptionTypeImpl(this.txfUsername.getText(), getDescription(), Double.valueOf(getUnitPrice()));
    			this.subscriptionRepo.add(subscription);
    			clearAll();
        	}
        }
    }

    public void clearAll() {
        this.txfUsername.clear();
        this.txfDescription.clear();
        this.txfUnitPrice.clear();
    }

    public boolean isFilledOut() {
    	String error="Alcuni campi non sono stati compilati\n";
        if (this.txfUsername.getText().isEmpty()) {
            error+=" username \n";
        }
        if (this.txfDescription.getText().isEmpty()) {
            error+=" descrizione \n";
        }
        if (this.txfUnitPrice.getText().isEmpty()) {
            error+=" prezzo\n";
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
        return text.matches("[0-9]{1,2}");
   }

    @Override
    public void onInit() {
        // TODO Auto-generated method stub

    }

    @Override
    public void onDisplay() {
        // TODO Auto-generated method stub

    }
}
