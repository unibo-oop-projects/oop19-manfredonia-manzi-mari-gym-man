package gymman.ui.customers;

import java.util.Optional;

import gymman.common.DuplicateEntityException;
import gymman.customers.AdditionalService;
import gymman.customers.AdditionalServiceRepository;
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

public class CreateServiceController implements Controller {

    private AdditionalServiceRepository addServiceRepo;
    private final NavigationService navService;
    private Optional<AdditionalService> service = Optional.empty();

    @FXML
    private TextField txfName;

    @FXML
    private TextArea txaDescription;

    @FXML
    private TextField txfPrice;

    @FXML
    private Button btnCreate;

    public CreateServiceController(AdditionalServiceRepository addServiceRepo,final NavigationService navService) {
        this.addServiceRepo=addServiceRepo;
        this.navService = navService;
    }

    public String getName() {
        return this.txfName.getText();
    }

    public String getDescription() {
        return this.txaDescription.getText();
    }

    public String getPrice() {
        return this.txfPrice.getText().trim();
    }

    public void initialize() {
        this.txfPrice.setTextFormatter(new TextFormatter<String>((TextFormatter.Change change)-> {
            String newText = change.getControlNewText();
            if(!newText.matches("^\\d{0,2}+[\\.]{0,1}\\d{0,2}$")) {
                return null;
            } else {
                return change;
            }
        }));
    }

    @FXML
    public void createService() {
        this.txfName.setStyle("");
        this.txaDescription.setStyle("");
        this.txfPrice.setStyle("");

        this.txfPrice.setText(this.txfPrice.getText().trim());

        if (!this.isFilledOut()) {

        }else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Creare il servizio aggiuntivo?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
                try {
                    AdditionalService.AdditionalServiceBuilder addServiceBuilder = AdditionalService.builder()
                        .name(this.txfName.getText().trim().toLowerCase())
                        .description(this.txaDescription.getText())
                        .price(Double.valueOf(this.txfPrice.getText()));
                if (this.service.isPresent()) {
                    addServiceBuilder.id(this.service.get().getId());
                }
                    this.addServiceRepo.add(addServiceBuilder.build());
                    clearAll();
                }catch (DuplicateEntityException e) {
                    Alert al = new Alert(AlertType.WARNING, "Questo servizio risulta già presente", ButtonType.OK);
                    al.showAndWait();
                }catch (NumberFormatException e) {
                    Alert a = new Alert(AlertType.ERROR, "Inserito valore non valido nel campo prezzo", ButtonType.OK);
                    a.showAndWait();
                }
            }
        }
    }

    public void clearAll() {
        this.txfName.clear();
        this.txaDescription.clear();
        this.txfPrice.clear();
    }

    public boolean isFilledOut() {
        boolean check=false;
        String error="I seguenti campi non sono stati compilati\n";
        if (getName().isEmpty()) {
            this.highlight(this.txfName);
            error+=" nome \n";
            check=true;
        }
        if (getDescription().isEmpty()) {
            this.highlight(this.txaDescription);
            error+=" descrizione \n";
            check=true;
        }
        if (getPrice().isEmpty()) {
            this.highlight(this.txfPrice);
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
        this.txfName.setStyle("");
        this.txaDescription.setStyle("");
        this.txfPrice.setStyle("");
        final Object addServiceObj = this.navService.getNavParams().get("addService");
        if (addServiceObj != null && AdditionalService.class.isInstance(addServiceObj)) {
            final AdditionalService service = AdditionalService.class.cast(addServiceObj);
            this.service = Optional.of(service);
            this.txfName.setText(service.getName());
            this.txaDescription.setText(service.getDescription());
            this.txfPrice.setText(String.valueOf(service.getPrice()));
        }

    }

}
