package gymman.ui.infoclient;

import java.math.BigDecimal;
import java.util.Optional;

import gymman.auth.AuthService;
import gymman.customers.AdditionalService;
import gymman.customers.AdditionalServiceRepository;
import gymman.customers.Customer;
import gymman.customers.Registration;
import gymman.customers.RegistrationRepository;
import gymman.infoclient.Bmi;
import gymman.infoclient.BmiRepository;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;

public class InfoClientController implements Controller {

    @FXML private Label lblNameSurname;
    @FXML private Label lblDate;
    @FXML private Label lblFiscalCode;
    @FXML private Label lblEmail;
    @FXML private Label lblPhone;
    @FXML private Label lblWeight;
    @FXML private Label lblHeight;
    @FXML private Label lblBMI;
    @FXML private Label lblTipologiaAbb;
    @FXML private Label lblDataAbb;
    @FXML private Label lblDurataAbb;
    @FXML private Button btnUpdates;
    @FXML private Button btnScheda;
    @FXML private GridPane grdGraphBmi;
    @FXML private Label lblBmi1;
    @FXML private Label lblBmi2;
    @FXML private Label lblBmi3;
    @FXML private Label lblBmi4;
    @FXML private Label lblBmi5;
    @FXML private Label lblBmi6;
    @FXML private Label lblBmi7;
    @FXML private Label lblBmi8;
    @FXML private Label lblBmi9;
    @FXML private Label lblBmi10;
    @FXML private Label lblBmi11;
    @FXML private Label lblBmi12;
    @FXML private Label lblNameTutor;
    @FXML private TableView<AdditionalService> serviceTable;
    @FXML private TableColumn<AdditionalService, String> nameCol;
    @FXML private TableColumn<AdditionalService, String> descriptionCol;

    private final BmiRepository bmirepo;
    private Optional<Customer> customer = Optional.empty();

 // CA    private ObservableList<AdditionalService> values = FXCollections.observableArrayList();

    private AdditionalServiceRepository serviceRepo;
    private final RegistrationRepository regiRepo;
    private final NavigationService nav;
    private final AuthService authService;
// CA     id;


    public InfoClientController(
            AdditionalServiceRepository serviceRepo,
            RegistrationRepository regiRepo,
            BmiRepository bmirepo,
            NavigationService nav,
            AuthService auth) {
        this.serviceRepo=serviceRepo;
        this.regiRepo = regiRepo;
        this.bmirepo = bmirepo;
        this.nav = nav;
        this.authService = auth;
    }

    public void initialize() {
    }

    @Override
    public void onDisplay() {
        clearAll();
        //PRIMO SETTORE DATI PERSONALI
        this.customer = Optional.empty();
        final Object customerObj = this.nav.getNavParams().get("customer");
        if(customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer cust = Customer.class.cast(customerObj);
            this.customer = Optional.of(cust);
            this.lblEmail.setText(cust.getEmail().toString());
            this.lblPhone.setText(cust.getTelephoneNumber().toString());
            this.lblFiscalCode.setText(cust.getFiscalCode().toString());
            this.lblDate.setText(cust.getBirthdate().toString());
            this.lblNameSurname.setText(cust.getFirstname().toString() + " " + cust.getLastname().toString());
            //String id = cust.getId();
            // SECONDO SETTORE CALCOLO BMI
            Optional<Bmi> bmis = this.bmirepo.getByCustomerId(cust.getId()).stream()
                    .sorted((a,b) -> b.getDate().compareTo(a.getDate()))
                    .findFirst();
           if(bmis.isPresent()) {
               this.lblHeight.setText(
                       bmis.get().getHeight().toString());
               this.lblWeight.setText(
                       bmis.get().getWeight().toString());
                   String valore = new BigDecimal(bmis.get().getBmicalc()).setScale(2,BigDecimal.ROUND_UP).toString();
               this.lblBMI.setText(valore + GetCalcBmi(valore));
           }
           // TERZO SETTORE ABBONAMENTI
           Optional<Registration> regis = this.regiRepo.getByIDClient(cust.getId()).stream().findFirst();
           if(regis.isPresent()) {
               this.lblDurataAbb.setText(String.valueOf(regis.get().getDuration()));
               this.lblDataAbb.setText(regis.get().getSigningDate().plusDays(regis.get().getDuration()*30).toString());
               this.lblTipologiaAbb.setText(regis.get().getType().getName().toString());
           }
           ObservableList<AdditionalService> values = FXCollections.observableArrayList(this.serviceRepo.getByIDClient(cust.getId()));
           if(!values.isEmpty()) {
               nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
               descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));
           }
        }
    }

   public void clearAll() {
       this.lblDate.setText("Data");
       this.lblBMI.setText("BMI");
       this.lblHeight.setText("Altezza");
       this.lblWeight.setText("Peso");
       this.lblEmail.setText("Email");
       this.lblFiscalCode.setText("Codice Fiscale");
       this.lblNameSurname.setText("Nome Cognome");
       this.lblPhone.setText("Numero Tel.");
       this.lblDataAbb.setText("Data Scadenza");
       this.lblDurataAbb.setText("Durata");
       this.lblTipologiaAbb.setText("Tipologia");
       initialize();
   }

   public String GetCalcBmi(String medias) {
       styleclear();
       Double media = Double.parseDouble(medias);
       if(media < 18.5) {
           this.lblBmi1.setStyle("-fx-background-color: #66c2ff ");
           this.lblBmi2.setStyle("-fx-background-color: #66c2ff ");
           return " Sottopeso";
      } else if ( media >= 18.5 && media <= 24.9) {
           this.lblBmi3.setStyle("-fx-background-color: Aqua");
           this.lblBmi4.setStyle("-fx-background-color: Aqua");
           return " Peso normale o forma";
       } else if (media >= 25.0 && media <= 29.9) {
           this.lblBmi5.setStyle("-fx-background-color: GreenYellow");
           this.lblBmi6.setStyle("-fx-background-color: GreenYellow");
           return " Sovrappeso (Pre-obesità)";
       } else if (media >= 30.0 && media <= 34.9) {
           this.lblBmi7.setStyle("-fx-background-color: Yellow");
           this.lblBmi8.setStyle("-fx-background-color: Yellow");
           return " Obesità di 1° classe";
       } else if (media >= 35.0 && media <= 39.9) {
           this.lblBmi9.setStyle("-fx-background-color: Orange");
           this.lblBmi10.setStyle("-fx-background-color: Orange");
           return " Obesità di 2° classe";
       } else if (media >= 40.0) {
           this.lblBmi11.setStyle("-fx-background-color: #ff6666");
           this.lblBmi12.setStyle("-fx-background-color: #ff6666");
           return " Obesità di 3° classe";
       } else {
           return " ";
       }
   }

    private void styleclear() {
        this.lblBmi1.setStyle("");
        this.lblBmi2.setStyle("");
        this.lblBmi3.setStyle("");
        this.lblBmi4.setStyle("");
        this.lblBmi5.setStyle("");
        this.lblBmi6.setStyle("");
        this.lblBmi7.setStyle("");
        this.lblBmi8.setStyle("");
        this.lblBmi9.setStyle("");
        this.lblBmi10.setStyle("");
        this.lblBmi11.setStyle("");
        this.lblBmi12.setStyle("");
    }

    @FXML
    public void Updates() {
        this.nav.getNavParams().set("customer", customer.get());
        this.nav.navigate("page_BMI_Page");
    }

    @FXML
    public void viewScheda() {
        this.nav.getNavParams().set("customer", customer.get());
        this.nav.navigate("page_trainingProgram");

    }

}
