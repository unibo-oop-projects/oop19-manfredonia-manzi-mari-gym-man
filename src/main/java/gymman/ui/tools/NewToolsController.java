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
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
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

    @FXML private Button btncrea;

    @FXML private TextField txtname;

    @FXML private TextArea txtdescrizione;

    @FXML private TextField txtmanutenzione;

    @FXML private TextField txtnumserie;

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
            this.txtname.setText(tool.getName());
            this.txtdescrizione.setText(tool.getDesc());
            this.txtmanutenzione.setText(tool.getMaintenance().toString());
            this.txtnumserie.setText(tool.getNumSerial());
        }
    }

    public String getName() {
        return this.txtname.getText();
    }

    public String getDescription() {
        return this.txtdescrizione.getText();
    }

    public String getManutenzione() {
        return this.txtmanutenzione.getText();
    }

    public String getNumSerie() {
        return this.txtnumserie.getText();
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
                try {
                Tools tools = new ToolsImpl(id,
                                            getName().toLowerCase().trim(),
                                            getDescription(),
                                            getNumSerie().toUpperCase().trim(),
                                            Integer.valueOf(getManutenzione()));
                    this.toolsRepositoryImpl.add(tools);
                    this.nav.backOr("page_SearchTool_Page");
                    clearAll();

                } catch (DuplicateEntityException e) {
                    alert=new Alert(AlertType.WARNING,"Esiste già un Attrezzo con questo Nome - Seriale",ButtonType.OK);
                    alert.showAndWait();
                } catch (NumberFormatException e) {
                    alert=new Alert(AlertType.WARNING,"Valore Manutenzione Errato",ButtonType.OK);
                    alert.showAndWait();
                }
            }
        }
    }
    public boolean isFilledOut() {
        String er= "Errore nei i campi\n";
        String error = er;
        if (this.txtname.getText().trim().length() == 0 ) {
            this.highlight(this.txtname);
            error += "- Nome\n";
        }else {
            this.txtname.setStyle("");
        }
        if (this.txtdescrizione.getText().trim().length() == 0) {
            this.highlight(this.txtdescrizione);
            error += "- Descrizione\n";
        }else {
            this.txtdescrizione.setStyle("");
        }
        if (this.txtmanutenzione.getText().isEmpty()) {
            this.highlight(this.txtmanutenzione);
            error += "- Periodo manutenzione";
            error += "\n";
        }else {
            this.txtmanutenzione.setStyle("");
        }
        if(this.txtnumserie.getText().trim().length()== 0) {
            this.highlight(this.txtnumserie);
            error += "- Seriale \n";
        }else {
            this.txtnumserie.setStyle("");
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
        this.txtname.clear();
        this.txtdescrizione.clear();
        this.txtmanutenzione.clear();
        this.txtnumserie.clear();
        initialize();
    }

    private void highlight(Control cont) {
        cont.setStyle("-fx-border-color: red");
    }
}
