package gymman.ui.infoclient;

import java.time.LocalDateTime;
import java.util.Optional;
import gymman.auth.AuthService;
import gymman.common.DuplicateEntityException;
import gymman.customers.Customer;
import gymman.infoclient.Bmi;
import gymman.infoclient.BmiImpl;
import gymman.infoclient.BmiRepository;
import gymman.ui.ButtonsCellFactory;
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

    @FXML private TextField txtWeight;
    @FXML private TextField txtHeight;
    @FXML private TableView<Bmi> lstBMI;
    @FXML private TableColumn<Bmi, Double> clmWeight;
    @FXML private TableColumn<Bmi, Double> clmHeight;
    @FXML private TableColumn<Bmi, LocalDateTime> clmDate;
    @FXML private TableColumn<Bmi, Void> clmButtons;

    private final BmiRepository bmirepo;
    private final NavigationService nav;
    private final AuthService authService;
    Optional<Customer> customer = Optional.empty();
    Optional<Bmi> bmi = Optional.empty();
    private ObservableList<Bmi> listbmi = FXCollections.observableArrayList();


    public BMIController(
            BmiRepository bmirepo,
            NavigationService nav,
            AuthService auth)
    {
        this.bmirepo = bmirepo;
        this.nav = nav;
        this.authService = auth;
    }

    public Double getWeight() {
        return Double.valueOf(this.txtWeight.getText());
    }

    public Double getHeight() {
        return Double.valueOf(this.txtHeight.getText());
    }

    public LocalDateTime getData() {
        return LocalDateTime.now();
    }


    public void initialize() {

        this.clmWeight.setCellValueFactory(new PropertyValueFactory<>("weight"));
        this.clmHeight.setCellValueFactory(new PropertyValueFactory<>("height"));
        this.clmDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        final ButtonsCellFactory<Bmi> factory = new ButtonsCellFactory<>(4,4);
        factory.addButton("Modifica", (bmi) ->{
            //
        });
        factory.addButton("Elimina", bmi -> {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Sicuro di Cancellare?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
            bmirepo.remove(bmi);
            lstBMI.getItems().remove(bmi);
            //lstBMI.getItems().remove(bmi);
            }
        });

        this.clmButtons.setCellFactory(factory.getFactory());
        //this.lstBMI.
    }


    private void cleartxt() {
        this.txtHeight.setText("");
        this.txtWeight.setText("");
    }

    @Override
    public void onDisplay() {
        cleartxt();
        this.customer = Optional.empty();
        final Object customerObj = this.nav.getNavParams().get("customer");
        if(customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer cust = Customer.class.cast(customerObj);
            this.customer = Optional.of(cust);
            this.lstBMI.setItems(
            listbmi.filtered(c -> c.getCustomerID().equals(cust.getId())));
        }

        this.bmi = Optional.empty();
        final Object bmiObj = this.nav.getNavParams().get("bmi");
        if(bmiObj != null && Bmi.class.isInstance(bmiObj)){
            final Bmi bmis = Bmi.class.cast(bmiObj);
            this.bmi = Optional.of(bmis);
            this.txtHeight.setText(bmi.get().getHeight().toString());
            this.txtWeight.setText(bmi.get().getWeight().toString());
        }


    }


    @FXML
    public void create() throws DuplicateEntityException {
        if(!this.isFilledOut()) {
        }else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Aggiungere i dati?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
                Bmi bmis = new BmiImpl(getWeight(),
                                       getHeight(),
                                       getData(),
                                       this.customer.get().getId());
                listbmi.add(bmis);
                //listbmi.get(listbmi.size()-1).getHeight().toString();
                //listbmi.get(listbmi.size()-1).getWeight().toString();
                //System.out.println(listbmi.get(listbmi.size()-1).getHeight().toString());
                this.bmirepo.add(bmis);
                System.out.println(listbmi.get(listbmi.size()-1).getDate().toString());
                //this.nav.getNavParams().set("lista", listbmi);

                this.nav.getNavParams().set("customer", customer.get());
                this.nav.backOr("page_InfoClient_Page");
            }
        }
    }

    private boolean isFilledOut() {
        String er= "Errore nei i campi (inserire il punto non la virgola) \n";
        String error = er;
        if((!this.txtHeight.getText().trim().matches("[0-9]+(\\.[0-9]+){0,1}")
                || this.txtHeight.getText().trim().isEmpty())
                || !(Double.valueOf(this.txtHeight.getText()) > 0)) {
            this.highlight(this.txtHeight);
            er += " - Height";
        }else {
            this.txtHeight.setStyle("");
        }
        if((!this.txtWeight.getText().trim().matches("[0-9]+(\\.[0-9]+){0,1}")
                || this.txtWeight.getText().trim().isEmpty())
                || !(Double.valueOf(this.txtWeight.getText()) > 0)) {
            this.highlight(this.txtWeight);
            er += " - Weight";
        }else {
            this.txtWeight.setStyle("");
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



/*
 * BMI Peso * 1.3 / altezza ^ 2.5
 */
