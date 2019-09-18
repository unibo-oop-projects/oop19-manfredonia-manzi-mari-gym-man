package gymman.ui.tools;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import gymman.auth.AuthService;
import gymman.common.DuplicateEntityException;
import gymman.tools.ToolRepository;
import gymman.tools.Tools;
import gymman.tools.ToolsImpl;
import gymman.tools.Type;
import gymman.tools.TypeImpl;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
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

public class NewToolsController implements Controller{

    private final ToolRepository  toolsRepositoryImpl;
    private final NavigationService nav;

    @FXML private Button creabtn;

    @FXML private TextField nametxt;

    @FXML private TextArea desctxt;

    @FXML private TextField manutenzionetxt;

    @FXML private TextField numserietxt;

    List<Type> type = new ArrayList<Type>();

    private Optional<Tools> tool = Optional.empty();

    public NewToolsController(
             ToolRepository tools,
             NavigationService nav,
             AuthService auth
            ) {
        this.toolsRepositoryImpl = tools;
        this.nav = nav;
    }

    @FXML
    private void initialize() {
    }

    @Override
    public void onDisplay() {
        this.tool = Optional.empty();
        
        final Object toolObj = this.nav.getNavParams().get("tool");
        if (toolObj != null && Tools.class.isInstance(toolObj)) {
            final Tools tool = Tools.class.cast(toolObj);
            this.tool = Optional.of(tool);
            this.nametxt.setText(tool.getName());
            this.desctxt.setText(tool.getDesc());
            this.manutenzionetxt.setText(tool.getMaintenance().toString());
            this.numserietxt.setText(tool.getNumSerial());
        }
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


    @FXML public void create()  {
    if (!this.isFilledOut()) {
        }else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Creare l'attrezzo?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
                String id = null;
                if (this.tool.isPresent()) {
                    id = this.tool.get().getId();
                }
                Tools tools = new ToolsImpl(id,
                                            getName(),
                                            getDescription(),
                                            getNumSerie(),
                                            Integer.valueOf(getManutenzione()));
                
                try {
                    this.toolsRepositoryImpl.add(tools);
                    this.nav.backOr("SearchTool_Page");
                } catch (DuplicateEntityException e) {
                    alert=new Alert(AlertType.WARNING,"Esiste già un Attrezzo con questo Nome - Seriale",ButtonType.OK);
                    alert.showAndWait();
                }
               
              //  System.out.println(toolsRepositoryImpl.contains(tools) +" \n");
               // System.out.println(tools.getName() + "\n" + tools.getDesc() + "\n" + tools.getNumSerial() + "\n" + tools.getMaintenance()+ "\n");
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
        //if(this.manutenzionetxt)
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
            error += "- Seriale \n";
        }else {
            this.numserietxt.setStyle("");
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
        this.numserietxt.clear();
        initialize();
    }

    private void highlight(Control cont) {
        cont.setStyle("-fx-border-color: red");
    }

    public boolean checkValue(String text) {
        try {
            if(!(Integer.parseInt(text) > 12 || Integer.parseInt(text) < 0 )){
                return true;
            }
        } catch (NumberFormatException e) {
            return false;
        }
        return false;
        
   }

   


}
