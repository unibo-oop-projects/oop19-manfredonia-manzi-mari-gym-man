package gymman.ui.roles;

import java.util.HashSet;
import java.util.List;

import gymman.auth.AuthService;
import gymman.auth.Permission;
import gymman.auth.Role;
import gymman.auth.RoleRepository;
import gymman.common.DuplicateEntityException;
import gymman.ui.Controller;
import gymman.ui.navigation.Navigator;
import gymman.ui.selectable_list.SelectableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class NewRoleController implements Controller {
    private final AuthService authService;
    private final RoleRepository roleRepo;
    private final Navigator nav;

    @FXML private TextField txtName;
    @FXML private TextArea txtDescription;
    @FXML private SelectableList<Permission> lstPermissions;

    private Alert alertMissingName = new Alert(AlertType.WARNING, "'Name' needs to be filled out.");
    private Alert alertDuplicateRole = new Alert(AlertType.WARNING, "A role with the same name already exists.");

    public NewRoleController(
        AuthService auth,
        RoleRepository roleRepo,
        Navigator nav
    ) {
        this.authService = auth;
        this.roleRepo = roleRepo;
        this.nav = nav;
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
        if (this.txtName.getText().trim().isEmpty()) {
            this.alertMissingName.showAndWait();
        }

        try {
            this.createRole(this.txtName.getText().trim(),
                            this.txtDescription.getText().trim(),
                            this.lstPermissions.getSelectedItems());
        } catch (DuplicateEntityException e) {
            this.alertDuplicateRole.showAndWait();
        }

        this.clearForm();
        this.nav.backOr("roles_list");
    }

    public void createRole(String name, String description, List<Permission> permissions) throws DuplicateEntityException {
        Role role = new Role.Builder(name)
            .description(description)
            .permissions(new HashSet<>(permissions))
            .build();
        
        this.roleRepo.add(role);
    }

    private void clearForm() {
        this.txtName.clear();
        this.txtDescription.clear();
        this.lstPermissions.clear();
    }
}