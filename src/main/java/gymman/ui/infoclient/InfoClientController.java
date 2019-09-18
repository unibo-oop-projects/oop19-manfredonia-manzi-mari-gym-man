package gymman.ui.infoclient;

import gymman.auth.AuthService;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class InfoClientController implements Controller {

    @FXML private TextField txtName;
    @FXML private TextField txthbd;
    @FXML private TextField txtCodice;
    @FXML private TextField txtSesso;
    @FXML private TextField txtAbbonamento;
    @FXML private TextField txtTipoAbbonamento;
    @FXML private TextField txtMassaMuscolare;
    @FXML private TextField txtAltezza;
    @FXML private TextField txtPeso;
    @FXML private TextField txtCirconferenz;
    @FXML private TextField txtNameTutor;
    @FXML private TextField txtAttivita;
      
    private final NavigationService nav;

   
    public InfoClientController(NavigationService nav,
            AuthService authService) {
        this.nav = nav;
    }

    public void initialize() {
    }

    @Override
    public void onDisplay() {
    

    }


}
