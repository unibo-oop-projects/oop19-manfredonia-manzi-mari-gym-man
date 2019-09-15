package gymman.ui.customers;

import gymman.common.DuplicateEntityException;
import gymman.customers.AdditionalService;
import gymman.customers.AdditionalServiceImpl;
import gymman.customers.AdditionalServiceRepository;
import gymman.ui.Controller;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Control;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class CreateServiceController implements Controller {

    private AdditionalServiceRepository addServiceRepo;

    @FXML
    private TextField txfName;

    @FXML
    private TextArea txfDescription;

    @FXML
    private TextField txfPrice;

    @FXML
    private Button btnCreate;

    public CreateServiceController(AdditionalServiceRepository addServiceRepo) {
        this.addServiceRepo=addServiceRepo;
    }

    public String getName() {
        return this.txfName.getText();
    }

    public String getDescription() {
        return this.txfDescription.getText();
    }

    public String getPrice() {
        return this.txfPrice.getText();
    }

    @FXML
    public void createService() {
        this.txfName.setStyle("");
        this.txfDescription.setStyle("");
        this.txfPrice.setStyle("");
        if (!this.isFilledOut()) {

        }else if (!this.checkValue(this.getPrice())) {
            this.highlight(this.txfPrice);
            Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido nel campo prezzo", ButtonType.OK);
            alert.showAndWait();
        }else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Creare il servizio aggiuntivo?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
                AdditionalService addService = new AdditionalServiceImpl(getName(), getDescription(), Double.valueOf(getPrice()));
                try {
                    this.addServiceRepo.add(addService);
                } catch (DuplicateEntityException e) {
                    Alert al = new Alert(AlertType.WARNING, "Questo servizio risulta già presente", ButtonType.OK);
                    al.showAndWait();
                }
                clearAll();
            }
        }
    }

    public void clearAll() {
        this.txfName.clear();
        this.txfDescription.clear();
        this.txfPrice.clear();
    }

    public boolean isFilledOut() {
        boolean check=false;
        String error="I seguenti campi non sono stati compilati\n";
        if (getName().isEmpty()) {
            this.highlight(this.txfName);
            error+=" name \n";
            check=true;
        }
        if (getDescription().isEmpty()) {
            this.highlight(this.txfDescription);
            error+=" descrizione \n";
            check=true;
        }
        if (getPrice().isEmpty()) {
            this.highlight(this.txfPrice);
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
