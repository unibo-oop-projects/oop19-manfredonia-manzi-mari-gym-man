package gymman.ui.dashboard;

import gymman.auth.AuthService;
import gymman.auth.NotLoggedInException;
import gymman.ui.Controller;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController implements Controller {

    private AuthService auth;

    @FXML
    private Label lblHello;

    public DashboardController(AuthService auth) {
        this.auth = auth;
    }

    @Override
    public void onDisplay() {
        String msg;
        try {
            msg = String.format("Ciao %s, scegli un'attività dal menù.",
                    this.auth.getLoggedInUser().getUsername());
            this.lblHello.setText(msg);
        } catch (NotLoggedInException e) {

        }
    }
}
