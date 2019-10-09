package gymman.ui.employees;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import gymman.auth.AuthService;
import gymman.common.DuplicateEntityException;
import gymman.employees.Employee;
import gymman.employees.EmployeeRepository;
import gymman.employees.EmployeeService;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

public class EditEmployeeController implements Controller {
    private final AuthService authService;
    private final EmployeeService employeeService;
    private final NavigationService nav;
    private Optional<Employee> employee = Optional.empty();

    @FXML
    private TextField txtId;
    @FXML
    private TextField txtUsername;
    @FXML
    private TextField txtFirstname;
    @FXML
    private TextField txtLastname;
    @FXML
    private TextField txtBirthdate;
    @FXML
    private TextField txtFiscalCode;
    @FXML
    private TextField txtAddress;
    @FXML
    private TextField txtPhone;
    @FXML private TextField txtPassword;
    @FXML private TextField txtPasswordAgain;

    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Alert alertMissingName = new Alert(AlertType.WARNING,
            "Firstname and lastname need to be filled out.");
    private Alert alertDuplicateRole = new Alert(AlertType.WARNING,
            "A role with the same name already exists.");

    public EditEmployeeController(AuthService auth, EmployeeService employeeService,
            NavigationService nav) {
        this.authService = auth;
        this.employeeService = employeeService;
        this.nav = nav;
    }

    @Override
    public void onDisplay() {
        this.clearForm();

        final Object employeeObj = this.nav.getNavParams().get("employee");
        if (employeeObj != null && Employee.class.isInstance(employeeObj)) {
            final Employee employee = Employee.class.cast(employeeObj);
            this.employee = Optional.of(employee);
            this.txtId.setText(employee.getId());
            this.txtFirstname.setText(employee.getFirstname());
            this.txtLastname.setText(employee.getLastname());
            this.txtBirthdate.setText(this.dateFormatter.format(employee.getBirthdate()));
            this.txtFiscalCode.setText(employee.getFiscalCode());
            this.txtAddress.setText(employee.getAddress());
            this.txtPhone.setText(employee.getPhone());
        }
    }

    @FXML
    public void initialize() {
    }

    @FXML
    public void onSaveClicked() {
        if (this.txtFirstname.getText().trim().isEmpty()
            || this.txtLastname.getText().trim().isEmpty()
        ) {
            this.alertMissingName.show();
            return;
        }

        if (this.txtPassword.getText().isEmpty()
            || this.txtPassword.getText().length() < 8
        ) {

        }

        Employee.EmployeeBuilder employeeBuilder;

        try {
            employeeBuilder = Employee.builder()
                .username(this.txtUsername.getText())
                .firstname(this.txtFirstname.getText())
                .lastname(this.txtLastname.getText())
                .birthdate(LocalDate.parse(txtBirthdate.getText(), dateFormatter))
                .fiscalCode(this.txtFiscalCode.getText())
                .address(this.txtAddress.getText()).phone(this.txtPhone.getText());
        } catch (DateTimeParseException e) {
            new Alert(AlertType.WARNING, "La data inserita non è corretta").show();
            return;
        } catch (IllegalArgumentException e) {
            new Alert(AlertType.WARNING, "Uno o più campi non sono corretti: " + e.getMessage()).show();
            return;
        }

        if (this.employee.isPresent()) {
            employeeBuilder.id(this.employee.get().getId());
        }

        try {
            if (this.employee.isPresent()) {
                this.employeeService.updateEmployee(employeeBuilder.build(), this.txtPassword.getText());
            } else {
                this.employeeService.addEmployee(employeeBuilder.build(), this.txtPassword.getText());
            }
            
            this.clearForm();
            this.nav.backOr("page_employee_list");
        } catch (DuplicateEntityException e) {
            this.alertDuplicateRole.showAndWait();
        }
    }

    private void clearForm() {
        this.txtId.clear();
        this.txtFirstname.clear();
        this.txtLastname.clear();
        this.txtBirthdate.clear();
        this.txtFiscalCode.clear();
        this.txtAddress.clear();
        this.txtPhone.clear();
    }
}
