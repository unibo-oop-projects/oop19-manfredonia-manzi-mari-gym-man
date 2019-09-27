package gymman.ui.employees;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import gymman.auth.AuthService;
import gymman.common.DuplicateEntityException;
import gymman.employees.Employee;
import gymman.employees.EmployeeRepository;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

public class EditEmployeeController implements Controller {
    private final AuthService authService;
    private final EmployeeRepository employeeRepo;
    private final NavigationService nav;
    private Optional<Employee> employee = Optional.empty();

    @FXML
    private TextField txtId;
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

    private List<TextField> inputs;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

    private Alert alertMissingName = new Alert(AlertType.WARNING,
            "'Name' needs to be filled out.");
    private Alert alertDuplicateRole = new Alert(AlertType.WARNING,
            "A role with the same name already exists.");

    public EditEmployeeController(AuthService auth, EmployeeRepository employeeRepo,
            NavigationService nav) {
        this.authService = auth;
        this.employeeRepo = employeeRepo;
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
            this.txtBirthdate.setText(this.dateFormat.format(employee.getBirthdate()));
            this.txtFiscalCode.setText(employee.getFiscalCode());
            this.txtAddress.setText(employee.getAddress());
            this.txtPhone.setText(employee.getPhone());
        }
    }

    @FXML
    public void initialize() {
        this.inputs = new ArrayList<>(Arrays.asList(this.txtFirstname, this.txtLastname,
                this.txtBirthdate, this.txtFiscalCode, this.txtAddress, this.txtPhone));
    }

    @FXML
    public void onSaveClicked() {

        Employee.EmployeeBuilder employeeBuilder;

        try {
            employeeBuilder = Employee.builder()
                .firstname(this.txtFirstname.getText())
                .lastname(this.txtLastname.getText())
                .birthdate(dateFormat.parse(txtBirthdate.getText()))
                .fiscalCode(this.txtFiscalCode.getText())
                .address(this.txtAddress.getText()).phone(this.txtPhone.getText());
        } catch (ParseException e) {
            // TODO alert
            return;
        }

        if (this.employee.isPresent()) {
            employeeBuilder.id(this.employee.get().getId());
        }

        try {
            this.employeeRepo.add(employeeBuilder.build());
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
