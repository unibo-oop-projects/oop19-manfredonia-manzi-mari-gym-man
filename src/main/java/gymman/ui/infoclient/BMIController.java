package gymman.ui.infoclient;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import gymman.auth.AuthService;
import gymman.common.DuplicateEntityException;
import gymman.customers.Customer;
import gymman.infoclient.Bmi;
import gymman.infoclient.BmiRepository;
import gymman.ui.ButtonsCellFactory;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.beans.property.SimpleStringProperty;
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
    @FXML private TableColumn<Bmi, String> clmDate;
    @FXML private TableColumn<Bmi, Void> clmButtons;

    private BmiRepository bmirepo;
    private final NavigationService nav;
    private final AuthService authService;
    Optional<Customer> customer = Optional.empty();
    Optional<Bmi> bminew = Optional.empty();
    Optional<Bmi> bmiedit = Optional.empty();
    private ObservableList<Bmi> listbmi = FXCollections.observableArrayList();

    private Alert alertDuplicateCustomer = new Alert(AlertType.WARNING, "Id uguale");

    public BMIController(
            BmiRepository bmirepo,
            NavigationService nav,
            AuthService auth)
    {
        this.bmirepo = bmirepo;
        this.nav = nav;
        this.authService = auth;
    }

    public void initialize() {

        this.clmWeight.setCellValueFactory(new PropertyValueFactory<>("weight"));
        this.clmHeight.setCellValueFactory(new PropertyValueFactory<>("height"));
        this.clmDate.setCellValueFactory(cellData ->
            new SimpleStringProperty(cellData.getValue().getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyy")))
            );
        final ButtonsCellFactory<Bmi> factory = new ButtonsCellFactory<>(4,4);
        factory.addButton("Modifica", (bmi) ->{
            bminew = Optional.of(bmi);
            System.out.println(bmi.getId());

            this.txtHeight.setText(bmi.getHeight().toString());
            this.txtWeight.setText(bmi.getWeight().toString());

        });
        factory.addButton("Elimina", bmi -> {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Sicuro di Cancellare?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult().equals(ButtonType.YES)) {
                bmirepo.remove(bmi);
                // System.out.println(lstBMI.getItems().get(0).getHeight().toString());
                this.nav.getNavParams().set("customer", customer.get());
                listbmi.remove(bmi);
                lstBMI.refresh();
            }
        });

        this.clmButtons.setCellFactory(factory.getFactory());
        this.lstBMI.setItems(listbmi);

    }


    private void cleartxt() {
        this.txtHeight.setText("");
        this.txtWeight.setText("");
    }

    @Override
    public void onDisplay() {
        cleartxt();

        this.listbmi.setAll(this.bmirepo.getAll());

        this.customer = Optional.empty();
        final Object customerObj = this.nav.getNavParams().get("customer");
        if(customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer cust = Customer.class.cast(customerObj);
            this.customer = Optional.of(cust);
            this.lstBMI.setItems(
                    listbmi.filtered(c -> c.getCustomerid().equals(cust.getId())));
            }

        this.bminew = Optional.empty();
        final Object bmiObj = this.nav.getNavParams().get("bmi");
        if(bmiObj != null && Bmi.class.isInstance(bmiObj)){
            final Bmi bmis = Bmi.class.cast(bmiObj);
            this.bminew = Optional.of(bmis);
            this.txtHeight.setText(bminew.get().getHeight().toString());
            this.txtWeight.setText(bminew.get().getWeight().toString());
        }
        this.nav.getNavParams().set("customer", customer.get());
    }


    @FXML
    public void create() throws DuplicateEntityException {
        if(this.isFilledOut()) {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Aggiungere i dati?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
                Bmi.BmiBuilder bmiBuilder = Bmi.builder()
                        .weight(Double.valueOf(this.txtWeight.getText().trim()))
                        .height(Double.valueOf(this.txtHeight.getText().trim()))
                        .date(LocalDateTime.now())
                        .customerid(this.customer.get().getId());

                if(this.bminew.isPresent()) {
                    bmiBuilder.id(this.bminew.get().getId());
                    System.out.println("bminew id " + this.bminew.get().getId());
                }
                try {
                    Bmi sad = bmiBuilder.build();
                    System.out.println(sad.getId());
                    this.bmirepo.add(sad);
                }catch (DuplicateEntityException e) {
                    this.alertDuplicateCustomer.showAndWait();
                }

                //listbmi.add(sad);
                cleartxt();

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
                || !(Double.valueOf(this.txtHeight.getText()) > 0.50 )
                || !(Double.valueOf(this.txtHeight.getText()) < 2.40 )
                ){
            this.highlight(this.txtHeight);
            er += " - Height";
        }else {
            this.txtHeight.setStyle("");
        }
        if((!this.txtWeight.getText().trim().matches("[0-9]+(\\.[0-9]+){0,1}")
                || this.txtWeight.getText().trim().isEmpty())
                || !(Double.valueOf(this.txtWeight.getText()) >20)
                || !(Double.valueOf(this.txtWeight.getText()) <300)
                ) {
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
