package gymman.ui.tool;

import gymman.auth.AuthService;
import gymman.auth.Permission;
import gymman.auth.PermissionImpl;
import gymman.tool.Tool;
import gymman.tool.ToolRepository;
import gymman.ui.ButtonsCellFactory;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class ToolController implements Controller {

    @FXML private Button btnNewTool;
    @FXML private TextField txtSearch;
    @FXML private TableView<Tool> lstTools;
    @FXML private TableColumn<Tool, String> colName;
    @FXML private TableColumn<Tool, String> colDescription;
    @FXML private TableColumn<Tool, String> colSerial;
    @FXML private TableColumn<Tool, String> colMaintenance;
    @FXML private TableColumn<Tool, Void> colButtons;

    private final ToolRepository toolRepo;
    private final NavigationService nav;
    private AuthService authService;
    private Permission createTool = new PermissionImpl("create_tool", "Creazione Attrezzo");
    private Permission editTool = new PermissionImpl("edit_tool", "Edit Attrezzo");
    private Permission deleteTool = new PermissionImpl("delete_tool", "Delete Attrezzo");

    private ObservableList<Tool> listTool = FXCollections.observableArrayList();

    public ToolController(ToolRepository toolRepo, NavigationService nav,
            AuthService authService) {
        this.toolRepo = toolRepo;
        this.nav = nav;
        this.authService = authService;
        this.authService.registerPermission(createTool);
        this.authService.registerPermission(editTool);
        this.authService.registerPermission(deleteTool);

    }

    public void initialize() {
        this.colName.setCellValueFactory(
                cellTool -> new ReadOnlyStringWrapper(cellTool.getValue().getName()));
        this.colDescription.setCellValueFactory(
                cellTool -> new ReadOnlyStringWrapper(cellTool.getValue().getDesc()));
        this.colSerial.setCellValueFactory(cellTool -> new ReadOnlyStringWrapper(
                cellTool.getValue().getNumseriale()));
        this.colMaintenance.setCellValueFactory(cellTool -> new ReadOnlyStringWrapper(
                cellTool.getValue().getMaintenance().toString()));

        final ButtonsCellFactory<Tool> factory = new ButtonsCellFactory<>(0,0);
        factory.addButton("Modifica", this.authService.userHasPermission(editTool),
                tool -> {
            this.nav.getNavParams().set("tool", tool);
            this.nav.navigate("page_Tool_Page");
        });
        factory.addButton("Elimina", this.authService.userHasPermission(deleteTool),
                tool -> {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Sicuro di Cancellare?", ButtonType.YES,ButtonType.NO);
            alert.showAndWait();
            if(alert.getResult()==ButtonType.YES) {
            toolRepo.remove(tool);
            lstTools.getItems().remove(tool);
            }
        });
        this.colButtons.setCellFactory(factory.getFactory());

        this.lstTools.setItems(this.listTool);
    }

    @Override
    public void onDisplay() {
        this.listTool.setAll(this.toolRepo.getAll());
        if(!this.authService.userHasPermission(createTool)) {
            this.btnNewTool.setDisable(true);
            }
    }

    @FXML
    public void onSearchTextChanged() {
        final String text = this.txtSearch.getText().toLowerCase();
        if (text.trim().isEmpty()) {
            this.listTool.setAll(this.toolRepo.getAll());
            return;
        }
        this.listTool.setAll(this.toolRepo.searchByName(text.toLowerCase()));
    }

    @FXML
    public void onNewToolsClicked() {
        this.nav.navigate("page_Tool_Page");
    }

}
