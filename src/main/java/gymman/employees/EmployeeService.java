package gymman.employees;

import java.util.Optional;

import gymman.auth.User;
import gymman.auth.UserRepository;

public class EmployeeService {
    private UserRepository userRepo;
    private EmployeeRepository employeeRepo;

    public EmployeeService(UserRepository userRepo, EmployeeRepository employeeRepo) {
        this.userRepo = userRepo;
        this.employeeRepo = employeeRepo;
    }

    public void addEmployee(Employee employee, String password) {
        User user = User.builder()
            .username(employee.getUsername())
            .password(password)
            .build();
        
        this.userRepo.add(user);
        this.employeeRepo.add(employee);
    }

    public void updateEmployee(Employee employee, String password) {
        Optional<User> existingUser = this.userRepo.getByUsername(employee.getUsername());

        if (!existingUser.isPresent()) {
            throw new RuntimeException("Nessun utente associato all'impiegato " + employee.toString());
        }

        User user = User.builder()
            .id(existingUser.get().getId())
            .username(employee.getUsername())
            .password(password)
            .build();
        
        this.userRepo.add(user);
        this.employeeRepo.add(employee);
    }
}