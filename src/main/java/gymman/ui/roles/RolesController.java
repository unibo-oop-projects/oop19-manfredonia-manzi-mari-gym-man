package gymman.ui.roles;

import gymman.auth.Role;
import gymman.auth.RoleRepository;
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

public class RolesController implements Controller {
    @FXML private TextField txtSearch;
    @FXML private Button btnNewRole;
    @FXML private TableView<Role> lstRoles;
    @FXML private TableColumn<Role, String> colName;
    @FXML private TableColumn<Role, String> colDescription;

    private final RoleRepository roleRepo;
    private final NavigationService nav;

    private ObservableList<Role> listData;

    public RolesController(
        RoleRepository roleRepo,
        NavigationService nav
    ) {
        this.roleRepo = roleRepo;
        this.nav = nav;
    }
    
    @FXML
    public void initialize() {
        this.colName.setCellValueFactory(
            cellData -> new ReadOnlyStringWrapper(cellData.getValue().getName())
        );
        this.colDescription.setCellValueFactory(
            cellData -> new ReadOnlyStringWrapper(cellData.getValue().getDescription())
        );

        this.listData = FXCollections.observableArrayList(this.roleRepo.getAll());
        this.lstRoles.setItems(this.listData);
    }

    @Override
    public void onInit() {
        
    }

    @Override
    public void onDisplay() {
        
    }

    @FXML
    public void onSearchTextChanged() {
        final String text = this.txtSearch.getText();
        if (text.trim().isEmpty()) {
            this.listData.setAll(this.roleRepo.getAll());
            return;
        }
        this.listData.setAll(this.roleRepo.searchByName(text));
    }

    @FXML
    public void onNewRoleClicked() {
        this.nav.navigate("new_role");
    }
}
