package gymman.ui.tools;

import java.awt.Checkbox;
import java.awt.TextArea;
import java.awt.TextField;

import gymman.ui.Controller;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class ToolsController implements Controller{

    @FXML private Button creabtn;

    @FXML private TextField nametxt;

    @FXML private TextArea desctxt;

    @FXML private TextField manutenzionetxt;

    @FXML private TextField numserietxt;

    @FXML private Checkbox spallebox;

    @FXML private Checkbox addominalibox;

    @FXML private Checkbox bicipitibox;

    @FXML private Checkbox tricipitibox;

    @FXML private Checkbox dorsalibox;

    @FXML private Checkbox gambebox;

    @Override
    public void onInit() {
        // TODO Auto-generated method stub

    }

    @Override
    public void onDisplay() {
        // TODO Auto-generated method stub

    }

    public boolean isChecked() {
        if(spallebox.val)
    }

    public boolean isFilledOut() {
        String error = "Non sono stati compilati tutti i campi";
        if (this.nametxt.getText().isEmpty()) {
            error += "nome";
        }
        if (this.desctxt.getText().isEmpty()) {
            error += "descrizione";
        }
        if (this.manutenzionetxt.getText().isEmpty()) {
            error += "periodo manutenzione";
        }
        return true;

    }
}
