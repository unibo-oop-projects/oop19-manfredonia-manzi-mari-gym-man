package gymman.ui.roles;

import gymman.auth.AuthService;
import gymman.auth.Permission;
import gymman.auth.RoleRepository;
import gymman.ui.Controller;
import gymman.ui.selectable_list.SelectableList;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class NewRoleController implements Controller {
    private final AuthService authService;
    private final RoleRepository roleRepo;

    @FXML private TextField txtName;
    @FXML private TextArea txtDescription;
    @FXML private SelectableList<Permission> lstPermissions;

    public NewRoleController(
        AuthService auth,
        RoleRepository roleRepo
    ) {
        this.authService = auth;
        this.roleRepo = roleRepo;
    }

    @Override
    public void onInit() {

    }

    @Override
    public void onDisplay() {

    }
    
    @FXML
    public void initialize() {
        this.lstPermissions.setItems(this.authService.getRegisteredPermissions());
    }

    @FXML
    public void onSaveClicked() {

    }

    
}