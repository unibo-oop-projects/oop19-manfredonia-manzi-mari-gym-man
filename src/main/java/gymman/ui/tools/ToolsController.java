package gymman.ui.tools;



import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import gymman.auth.AuthService;
import gymman.common.DuplicateEntityException;
import gymman.tools.Tools;
import gymman.tools.ToolsImpl;
import gymman.tools.ToolsRepositoryImpl;
import gymman.tools.Type;
import gymman.tools.TypeImpl;
import gymman.ui.Controller;
import gymman.ui.navigation.Navigator;
import gymman.ui.selectable_list.SelectableList;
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

    @FXML private SelectableList<Type> lstTypes;
    List<Type> type = new ArrayList<Type>();
     //(Spalle","Addominali","Bicipiti","Tripiciti","Dorsali","Gambe";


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
        type.add(new TypeImpl("Spalle"));
        type.add(new TypeImpl("Addominali"));
        type.add(new TypeImpl("Bicipiti"));
        type.add(new TypeImpl("Tripiciti"));
        type.add(new TypeImpl("Dorsali"));
        type.add(new TypeImpl("Gambe"));
        this.lstTypes.setItems(this.type);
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
        System.out.println(lstTypes.getSelectedItems());

        if (!this.isFilledOut()) {
        }else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Creare l'attrezzo?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
                Tools tools = new ToolsImpl(getName(), getDescription(), getNumserie(), Integer.valueOf(getManutenzione()), lstTypes.getSelectedItems());
                this.toolsRepositoryImpl.add(tools);
            }
        }
    }

    public boolean isFilledOut() {
        String er= "Errore nei i campi\n";
        String error = er;
        if (this.nametxt.getText().trim().length() == 0) {
            error += "- Nome\n";
        }
        if (this.desctxt.getText().trim().length() == 0) {
            error += "- Descrizione\n";
        }
        if (this.manutenzionetxt.getText().isEmpty()) {
            error += "- Periodo manutenzione\n";
        }
        if (!this.manutenzionetxt.getText().isEmpty() && !this.checkValue(this.getManutenzione())) {
            error += "- Valore non valido nella casella: Manutenzione\n";
        }
        if (this.lstTypes.getSelectedItems().isEmpty()) {
            error += "- Tipologia Allenamento\n";
        }
        if (error != er ) {
            Alert alert=new Alert(AlertType.WARNING,error,ButtonType.OK);
            alert.showAndWait();
            return false;
        }else {
            return true;
        }
    }


    public boolean checkValue(String text) {
        return text.matches("[0-9]{1,2}");
   }
}
