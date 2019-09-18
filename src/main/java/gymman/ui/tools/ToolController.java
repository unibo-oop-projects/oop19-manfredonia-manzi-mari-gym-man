package gymman.ui.tools;

import java.util.stream.Collectors;
import java.util.stream.Stream;

import gymman.auth.AuthService;
import gymman.tools.ToolRepository;
import gymman.tools.Tools;
import gymman.ui.ButtonsCellFactory;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class ToolController implements Controller {

    @FXML private Button btnNewTool;
    @FXML private TextField txtSearch;
    @FXML private TableView<Tools> lstTools;
    @FXML private TableColumn<Tools, String> colName;
    @FXML private TableColumn<Tools, String> colDescription;
    @FXML private TableColumn<Tools, String> colSerial;
    @FXML private TableColumn<Tools, String> colMaintenance;
    @FXML private TableColumn<Tools, Void> colButtons;

    private final ToolRepository toolRepo;
    private final NavigationService nav;

    private ObservableList<Tools> listTool = FXCollections.observableArrayList();

    public ToolController(ToolRepository toolRepo, NavigationService nav,
            AuthService authService) {
        this.toolRepo = toolRepo;
        this.nav = nav;

    }

    public void initialize() {
        this.colName.setCellValueFactory(
                cellTool -> new ReadOnlyStringWrapper(cellTool.getValue().getName()));
        this.colDescription.setCellValueFactory(
                cellTool -> new ReadOnlyStringWrapper(cellTool.getValue().getDesc()));
        this.colSerial.setCellValueFactory(cellTool -> new ReadOnlyStringWrapper(
                cellTool.getValue().getNumSerial()));
        this.colMaintenance.setCellValueFactory(cellTool -> new ReadOnlyStringWrapper(
                cellTool.getValue().getMaintenance().toString()));

        final ButtonsCellFactory<Tools> factory = new ButtonsCellFactory<>(4, 4);
        factory.addButton("Edit", (tool) -> {
            this.nav.getNavParams().set("tool", tool);
            this.nav.navigate("Tool_Page");
        });
        factory.addButton("Delete", (tool) -> {
            toolRepo.remove(tool);
            lstTools.getItems().remove(tool);
        });
        this.colButtons.setCellFactory(factory.getFactory());

        this.lstTools.setItems(this.listTool);
    }

    @Override
    public void onDisplay() {
        this.listTool.setAll(this.toolRepo.getAll());
        System.out.println(listTool.listIterator());
    }

    @FXML
    public void onSearchTextChanged() {
        final String text = this.txtSearch.getText();
        if (text.trim().isEmpty()) {
            this.listTool.setAll(this.toolRepo.getAll());
            return;
        }
        //this.listTool.setAll(Stream.of(this.toolRepo.searchByName(text).stream()).flatMap(e->e).distinct().collect(Collectors.toList()));

        this.listTool.setAll(this.toolRepo.searchByName(text));
    }

    @FXML
    public void onNewToolsClicked() {
        this.nav.navigate("Tool_Page");
    }

}
