package gymman.ui.infoclient;

import gymman.auth.AuthService;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class LoginClientController implements Controller {

    @FXML private TextField txtUserName;
    @FXML private TextField txtEmail;
    @FXML private Button btnlogin;


    private final NavigationService nav;


    public LoginClientController(NavigationService nav,
            AuthService authService) {
        this.nav = nav;
    }

    public void initialize() {
    }


    @Override
    public void onDisplay() {
        // TODO Auto-generated method stub

    }



}
