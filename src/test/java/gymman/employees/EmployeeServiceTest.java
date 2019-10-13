package gymman.employees;

import static org.junit.Assert.assertThat;
import static org.mockito.Mockito.when;
import static org.hamcrest.CoreMatchers.*;
import java.util.Optional;

import org.junit.*;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import gymman.auth.User;
import gymman.auth.UserRepository;

public class EmployeeServiceTest {

    private EmployeeService serv;
    private UserRepository userRepo;
    private Employee empl1;
    private Employee empl2;
    private User user2;

    @Before
    public void setUp() {
        this.empl1 = Employee.builder()
                .username("pippo")
                .firstname("pippo")
                .lastname("pippo")
                .fiscalCode("abc")
                .build();

        this.empl2 = Employee.builder()
                .username("pluto")
                .firstname("pluto")
                .lastname("pluto")
                .fiscalCode("def")
                .build();

        this.user2 = User.builder()
                .username("pluto")
                .password("foobar1234")
                .build();

        this.userRepo = Mockito.mock(UserRepository.class);
        EmployeeRepository employeeRepo = Mockito.mock(EmployeeRepository.class);

        when(employeeRepo.getByUsername(this.empl2.getUsername())).thenReturn(Optional.of(this.empl2));
        when(userRepo.getByUsername(this.user2.getUsername())).thenReturn(Optional.of(this.user2));

        this.serv = new EmployeeService(userRepo, employeeRepo);
    }

    @Test
    public void testShouldAddNewEmployee() {
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        this.serv.addEmployee(this.empl1, "foobar1234");

        Mockito.verify(this.userRepo).add(captor.capture());
        assertThat(captor.getValue().getUsername(), is(this.empl1.getUsername()));
    }

    @Test
    public void testShouldUpdateExistingEmployee() {
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        this.serv.addEmployee(this.empl2, "foobar1234567");

        Mockito.verify(this.userRepo).add(captor.capture());

        User savedUser = captor.getValue();

        assertThat(savedUser.getUsername(), is(this.user2.getUsername()));
        assertThat(savedUser.getId(), is(this.user2.getId()));
        assertThat(savedUser.getPassword(), is(User.getHash("foobar1234567")));
    }

    @Test
    public void testShouldUseExistingPasswordWhenEmpty() {
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        this.serv.addEmployee(this.empl2, "");

        Mockito.verify(this.userRepo).add(captor.capture());

        assertThat(captor.getValue().getPassword(), is(User.getHash("foobar1234")));
    }
}
