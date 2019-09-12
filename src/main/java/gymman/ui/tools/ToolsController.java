package gymman.ui.tools;



import java.util.UUID;

import gymman.auth.AuthService;
import gymman.common.DuplicateEntityException;
import gymman.tools.Tools;
import gymman.tools.ToolsImpl;
import gymman.tools.ToolsRepositoryImpl;
import gymman.ui.Controller;
import gymman.ui.navigation.Navigator;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ToolsController implements Controller{

    private ToolsRepositoryImpl  toolsRepositoryImpl;

    @FXML private Button creabtn;

    @FXML private TextField nametxt;

    @FXML private TextArea desctxt;

    @FXML private TextField manutenzionetxt;

    @FXML private TextField numserietxt;


    public ToolsController(
            ToolsRepositoryImpl tools,
             Navigator nav,
             AuthService auth
            ) {
        this.toolsRepositoryImpl = tools;

    }

    @FXML
    private void initialize() {
        getNumserie();
    }


    @Override
    public void onInit() {

    }

    @Override
    public void onDisplay() {
        // TODO Auto-generated method stub
    }

    public String getName() {
        return this.nametxt.getText();
    }

    public String getDescription() {
        return this.desctxt.getText();
    }

    public String getManutenzione() {
        return this.manutenzionetxt.getText();
    }

    public String getNumserie() {
        this.numserietxt.setText(UUID.randomUUID().toString());
        return this.numserietxt.getText();
    }



    @FXML public void create() throws DuplicateEntityException {

        System.out.println(toolsRepositoryImpl.contains(new ToolsImpl("tapirulan","serve per correre", "asd4234adadsa", 5)));
        if (!this.checkValue(this.getManutenzione())) {
            Alert alert = new Alert(AlertType.WARNING, "Inserito valore non valido", ButtonType.OK);
            alert.showAndWait();

        }else if(!this.isFilledOut()) {
        }else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Creare l'attrezzo?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
                Tools tools = new ToolsImpl(getName(), getDescription(), getNumserie(), Integer.valueOf(getManutenzione()));
                this.toolsRepositoryImpl.add(tools);
                System.out.println(tools.getNumSerial());
                System.out.println(tools.getName());

            }
        }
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


    public boolean checkValue(String text) {
        return text.matches("[0-9]{1,2}");
   }
}
