package gymman.employees;

import java.util.Optional;

import gymman.auth.User;
import gymman.auth.UserRepository;

public class EmployeeService {
    private final UserRepository userRepo;
    private final EmployeeRepository employeeRepo;

    public EmployeeService(UserRepository userRepo, EmployeeRepository employeeRepo) {
        this.userRepo = userRepo;
        this.employeeRepo = employeeRepo;
    }

    public void addEmployee(Employee employee, String password) {
        Optional<User> existingUser = this.userRepo.getByUsername(employee.getUsername());

        if (!existingUser.isPresent()) {
            handleNewEmployee(employee, password);
            return;
        }

        this.handleExistingEmployee(employee, password, existingUser.get());
    }

    private void handleNewEmployee(Employee employee, String password) {
        User user = User.builder()
                .username(employee.getUsername())
                .password(password)
                .build();

        this.userRepo.add(user);
        this.employeeRepo.add(employee);
    }

    private void handleExistingEmployee(Employee employee, String password, User existingUser) {
        User.UserBuilder userBuilder = User.builder()
                .id(existingUser.getId())
                .username(employee.getUsername());

        User user;

        if (password.isEmpty()) {
            user = userBuilder.passwordHash(existingUser.getPassword()).build();
        } else {
            user = userBuilder.password(password).build();
        }

        this.userRepo.add(user);
        this.employeeRepo.add(employee);
    }
}
