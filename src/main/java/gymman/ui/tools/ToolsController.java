package gymman.ui.tools;



import java.util.ArrayList;
import java.util.List;
import gymman.auth.AuthService;
import gymman.common.DuplicateEntityException;
import gymman.tools.ToolRepository;
import gymman.tools.Tools;
import gymman.tools.ToolsImpl;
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
import javafx.scene.control.Control;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ToolsController implements Controller{

    private final ToolRepository  toolsRepositoryImpl;
    private final Navigator nav;

    @FXML private Button creabtn;

    @FXML private TextField nametxt;

    @FXML private TextArea desctxt;

    @FXML private TextField manutenzionetxt;

    @FXML private TextField numserietxt;

    @FXML private SelectableList<Type> lstTypes;
    List<Type> type = new ArrayList<Type>();

    public ToolsController(
             ToolRepository tools,
             Navigator nav,
             AuthService auth
            ) {
        this.toolsRepositoryImpl = tools;
        this.nav = nav;
    }

    @FXML
    private void initialize() {
       lstItems();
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

    public String getNumSerie() {
        return this.numserietxt.getText();

    }


    @FXML public void create() throws DuplicateEntityException {
        System.out.println(lstTypes.getSelectedItems());
        if (!this.isFilledOut()) {
        }else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Creare l'attrezzo?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
                Tools tools = new ToolsImpl(
                                            getName(),
                                            getDescription(),
                                            getNumSerie(),
                                            Integer.valueOf(getManutenzione()),
                                            lstTypes.getSelectedItems());
                this.toolsRepositoryImpl.add(tools);
                this.nav.backOr("SearchTool_Page");

                System.out.println(tools.getName() + "\n" +
                                    tools.getDesc() + "\n" +
                                    tools.getNumSerial() + "\n" +
                                    tools.getMaintenance()+ "\n");
                clearAll();
            }
        }
    }

    public boolean isFilledOut() {
        String er= "Errore nei i campi\n";
        String error = er;
        if (this.nametxt.getText().trim().length() == 0 ) {
            this.highlight(this.nametxt);
            error += "- Nome\n";
        }else {
            this.nametxt.setStyle("");
        }
        if (this.desctxt.getText().trim().length() == 0) {
            this.highlight(this.desctxt);
            error += "- Descrizione\n";
        }else {
            this.desctxt.setStyle("");
        }
        if (this.manutenzionetxt.getText().isEmpty() || !this.checkValue(this.getManutenzione())) {
            this.highlight(this.manutenzionetxt);
            error += "- Periodo manutenzione";
            if(!this.manutenzionetxt.getText().isEmpty() && !this.checkValue(this.getManutenzione())) {
                error += " valore inserito errato";
            }
            error += "\n";
        }else {
            this.manutenzionetxt.setStyle("");
        }
        if(this.numserietxt.getText().trim().length()== 0) {
            this.highlight(this.numserietxt);
            error += "- Seriale (è composto da 10 caratteri alfanumerici) \n";
        }else {
            this.numserietxt.setStyle("");
        }
        if(this.numserietxt.getText().trim().length() != 10 && this.numserietxt.getText().trim().length() > 0) {
            this.highlight(this.numserietxt);
            error += "- Seriale (deve essere di 10 caratteri alfanumerici!) \n";
        }else {
            this.numserietxt.setStyle("");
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

    public void clearAll() {
        this.nametxt.clear();
        this.desctxt.clear();
        this.manutenzionetxt.clear();
        this.lstTypes.clear();
        this.numserietxt.clear();
        initialize();
    }

    private void highlight(Control cont) {
        cont.setStyle("-fx-border-color: red");
    }

    public void lstItems() {
        type.add(new TypeImpl("Spalle"));
        type.add(new TypeImpl("Addominali"));
        type.add(new TypeImpl("Bicipiti"));
        type.add(new TypeImpl("Tripiciti"));
        type.add(new TypeImpl("Dorsali"));
        type.add(new TypeImpl("Gambe"));
        this.lstTypes.setItems(this.type);
    }


    public boolean checkValue(String text) {
        return text.matches("[0-9]{1,2}");
   }
}
