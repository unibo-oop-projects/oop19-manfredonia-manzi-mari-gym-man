package gymman.employees;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import gymman.common.DuplicateEntityException;

import static org.hamcrest.CoreMatchers.*;

public class EmployeeRepositoryTest {

    private EmployeeRepository repo;

    @Before
    public void setUp() {
        this.repo = new EmployeeRepositoryImpl();
    }

    @Test(expected = DuplicateEntityException.class)
    public void testErrorWhenAddingEntityWithSameFiscalCode()
            throws DuplicateEntityException {
        Employee empl = Employee.builder().firstname("pippo").fiscalCode("abc").build();
        Employee empl2 = Employee.builder().firstname("pluto").fiscalCode("abc").build();

        this.repo.add(empl);
        this.repo.add(empl2);
    }

    @Test
    public void testSearchByName() throws DuplicateEntityException {
        Employee empl = Employee.builder().firstname("pippo").lastname("foo").fiscalCode("abc").build();
        Employee empl2 = Employee.builder().firstname("pluto").lastname("bar").fiscalCode("def").build();

        this.repo.add(empl);
        this.repo.add(empl2);

        assertThat(this.repo.searchByName("pip").contains(empl), is(true));
        assertThat(this.repo.searchByName("fo").contains(empl), is(true));
        assertThat(this.repo.searchByName("ar").contains(empl2), is(true));
        assertThat(this.repo.searchByName("pluto b").contains(empl2), is(true));
        assertThat(
            this.repo.searchByName("p").contains(empl)
            && this.repo.searchByName("p").contains(empl2),
            is(true)
        );
    }
}
