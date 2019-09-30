package gymman.ui.infoclient;

import java.util.Optional;

import gymman.auth.AuthService;
import gymman.customers.Customer;
import gymman.customers.CustomerRepository;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class InfoClientController implements Controller {

    @FXML private Label lblNomeCognome;
    @FXML private Label lblData;
    @FXML private Label lblCodiceFiscale;
    @FXML private Label lblEmail;
    @FXML private Label lblTelefono;
    @FXML private Label lblKg;
    @FXML private Label lblAltezza;


    private Optional<Customer> customer = Optional.empty();
    private final CustomerRepository custRepo;
    private final NavigationService nav;
    private final AuthService authService;


    public InfoClientController(
            CustomerRepository custRepo,
            NavigationService nav,
            AuthService auth) {
        this.custRepo = custRepo;
        this.nav = nav;
        this.authService = auth;
    }

    public void initialize() {
        this.lblAltezza.setText("0");
        this.lblKg.setText("0");
    }
    @Override
    public void onDisplay() {
        this.customer = Optional.empty();
        final Object customerObj = this.nav.getNavParams().get("customer");
        if(customerObj != null && Customer.class.isInstance(customerObj)) {
            final Customer cust = Customer.class.cast(customerObj);
            this.customer = Optional.of(cust);
            this.lblEmail.setText(cust.getEmail().toString());
            this.lblTelefono.setText(cust.getTelephoneNumber().toString());
            this.lblCodiceFiscale.setText(cust.getFiscalCode().toString());
            this.lblData.setText(cust.getBirthdate().toString());
            this.lblNomeCognome.setText(cust.getFirstname().toString() + " " + cust.getLastname().toString());
        }
        else {
            System.out.println("non entrato");
        }
    }

   @FXML
   public void Aggiorna() {
       this.nav.navigate("page_BMI_Page");
   }


}
