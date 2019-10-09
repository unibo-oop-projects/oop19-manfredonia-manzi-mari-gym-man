package gymman.employees;

import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.*;

import gymman.auth.UserRepository;

public class EmployeeServiceTest {

    private EmployeeService serv;
    private Employee empl1;

    @Before
    public void setUp() {
        this.empl1 = Employee.builder()
            .username("pippo")
            .firstname("pippo")
            .lastname("pippo")
            .fiscalCode("abc")
            .build();

        UserRepository userRepo = mock(UserRepository.class);
        when(userRepo.getByUsername(empl1.getUsername())).thenReturn(Optional.empty());

        EmployeeRepository employeeRepo = mock(EmployeeRepository.class);

        this.serv = new EmployeeService(userRepo, employeeRepo);
    }

    @Test(expected=RuntimeException.class)
    public void testErrorWhenUpdatingEmployeeWithNoUser() {
        this.serv.updateEmployee(this.empl1, "password");
    }
}