package gymman.ui.infoclient;

import java.time.LocalDate;
import java.util.Optional;

import gymman.auth.AuthService;
import gymman.customers.CustomerRepository;
import gymman.infoclient.Bmi;
import gymman.infoclient.BmiImpl;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Control;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;

public class BMIController implements Controller {

    @FXML private TextField txtKg;
    @FXML private TextField txtAltezza;
    @FXML private TableView<Bmi> lstBMI;
    @FXML private TableColumn<Bmi, Double> clmPeso;
    @FXML private TableColumn<Bmi, Double> clmAltezza;
    @FXML private TableColumn<Bmi, LocalDate> clmData;
    @FXML private TableColumn<Bmi, Void> clmButtons;

    private final CustomerRepository custRepo;
    private final NavigationService nav;
    private final AuthService authService;

    private Optional<Bmi> bmi = Optional.empty();

    private ObservableList<Bmi> listbmi = FXCollections.observableArrayList();

    public BMIController(
            CustomerRepository custRepo,
            NavigationService nav,
            AuthService auth) {
        this.custRepo = custRepo;
        this.nav = nav;
        this.authService = auth;
    }

    public void initialize() {
        this.clmPeso.setCellValueFactory(new PropertyValueFactory<>("kg"));
        this.clmAltezza.setCellValueFactory(new PropertyValueFactory<>("altezza"));
        this.clmData.setCellValueFactory(new PropertyValueFactory<>("data"));


  /*      factory.addButton("Delete", (tool) -> {
            toolRepo.remove(tool);
            lstBMI.getItems().remove(tool);
        });
        this.clmButtons.setCellFactory(factory.getFactory());

        this.lstBMI.setItems(this.listTool);
*/
    }

    public Double getKg() {
        return Double.valueOf(this.txtKg.getText());
    }

    public Double getAltezza() {
        return Double.valueOf(this.txtAltezza.getText());
    }

    public LocalDate getData() {
        return LocalDate.now();
    }
    @Override
    public void onDisplay() {
        this.lstBMI.setItems(listbmi);
    }

    @FXML
    public void create() {
        if(!this.isFilledOut()) {
        }else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Aggiungere i dati?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
                String id = null;
                Bmi bmis = new BmiImpl(getKg(), getAltezza(), getData());
                listbmi.add(bmis);
                this.nav.backOr("page_InfoClient_Page");
            }
        }
    }

    private boolean isFilledOut() {
        String er= "Errore nei i campi\n";
        String error = er;
        if(!this.txtAltezza.getText().trim().matches("[0-9,]") || this.txtAltezza.getText().trim().isEmpty()) {
            this.highlight(this.txtAltezza);
            er += " - Altezza";
        }else {
            this.txtAltezza.setStyle("");
        }
        if(!this.txtKg.getText().trim().matches("[0-9,]") || this.txtKg.getText().trim().isEmpty()) {
            this.highlight(this.txtKg);
            er += " - Kg";
        }else {
            this.txtKg.setStyle("");
        }
        if (error != er ) {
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
}
