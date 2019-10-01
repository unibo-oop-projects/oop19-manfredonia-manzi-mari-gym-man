package gymman.ui.infoclient;


import java.util.Optional;

import gymman.auth.AuthService;
import gymman.customers.Customer;
import gymman.customers.CustomerRepository;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class LoginClientController implements Controller {

    @FXML private TextField txtUserName;
    @FXML private TextField txtEmail;
    @FXML private Button btnlogin;
    Optional<Customer> customer = Optional.empty();

    private final NavigationService nav;
    private final CustomerRepository custRepo;

    public LoginClientController(CustomerRepository custRepo, NavigationService nav,
            AuthService authService) {
        this.custRepo = custRepo;
        this.nav = nav;
    }

    public void initialize() {
    }


    @Override
    public void onDisplay() {
        // TODO Auto-generated method stub

    }
    @FXML
    public void loginClient() {
        if(login()) {
            System.out.println(customer.get().getEmail());
            this.nav.getNavParams().set("customer", customer.get());
            this.nav.navigate("page_InfoClient_Page");
        }else{
            Alert alert = new Alert(AlertType.WARNING, "Dati Immessi Errati", ButtonType.OK);
            alert.showAndWait();
        }
    }
    public boolean login() {
        customer = custRepo.getAll().stream().filter(c -> c.getUsername().equals(this.txtUserName.getText()))
                                             .filter(c -> c.getEmail().equals(this.txtEmail.getText())).findFirst();
        return customer.isPresent();
    }



}
