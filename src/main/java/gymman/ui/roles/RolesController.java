package gymman.ui.roles;

import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import gymman.auth.AuthService;
import gymman.auth.Permission;
import gymman.auth.PermissionImpl;
import gymman.auth.Role;
import gymman.auth.RoleRepository;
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

public class RolesController implements Controller {
    private static final Logger logger = LogManager.getLogger("gymman");

    @FXML private TextField txtSearch;
    @FXML private Button btnNewRole;
    @FXML private TableView<Role> lstRoles;
    @FXML private TableColumn<Role, String> colName;
    @FXML private TableColumn<Role, String> colDescription;
    @FXML private TableColumn<Role, Void> colButtons;

    private final RoleRepository roleRepo;
    private final NavigationService nav;

    private ObservableList<Role> listData = FXCollections.observableArrayList();

    private final Permission PERM_VIEW_ROLES = new PermissionImpl("view_roles", "Can open roles page");
    private final Permission PERM_ADD_ROLE = new PermissionImpl("add_role", "Can add new roles");

    private final Alert alertDelete = new Alert(AlertType.CONFIRMATION, "Do you really want to delete this role?");

    public RolesController(
        RoleRepository roleRepo,
        NavigationService nav,
        AuthService auth
    ) {
        this.roleRepo = roleRepo;
        this.nav = nav;

        auth.registerPermission(PERM_VIEW_ROLES);
        auth.registerPermission(PERM_ADD_ROLE);
    }

    @FXML
    public void initialize() {
        this.colName.setCellValueFactory(
            cellData -> new ReadOnlyStringWrapper(cellData.getValue().getName())
        );

        this.colDescription.setCellValueFactory(
            cellData -> new ReadOnlyStringWrapper(cellData.getValue().getDescription())
        );

        final ButtonsCellFactory<Role> buttonsFactory = new ButtonsCellFactory<>(4, 4);

        buttonsFactory.addButton("Edit", role -> {
            this.nav.getNavParams().set("role", role);
            this.nav.navigate("new_role");
        });

        buttonsFactory.addButton("Delete", role -> {
            Optional<ButtonType> res = this.alertDelete.showAndWait();
            if (res.isPresent() && res.get() == ButtonType.OK) {
                this.roleRepo.remove(role);
                this.refreshList();
            }
        });

        this.colButtons.setCellFactory(buttonsFactory.getFactory());
        this.lstRoles.setItems(this.listData);
    }

    @Override
    public void onDisplay() {
        this.refreshList();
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

    private void refreshList() {
        this.listData.setAll(this.roleRepo.getAll());
    }
}
