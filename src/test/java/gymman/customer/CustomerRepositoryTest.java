package gymman.customer;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.fail;

import java.time.LocalDate;

import org.junit.Before;
import org.junit.Test;

import gymman.common.DuplicateEntityException;
import gymman.customers.Customer;
import gymman.customers.CustomerImpl;
import gymman.customers.CustomerRepository;
import gymman.customers.CustomerRepositoryImpl;

public class CustomerRepositoryTest {

    CustomerRepository repo;

    @Before
    public void setUp() throws Exception {
        this.repo = new CustomerRepositoryImpl();
    }

    @Test
    public void testCanAddCustomer() {
        Customer customer=new CustomerImpl("mred", "Mario", "Rossi", "RSSMRA80A01H199L", LocalDate.of(1980, 1, 1), "mariorossi@gmail.com", "3312468247");
        try {
            this.repo.add(customer);
        } catch (DuplicateEntityException e) {
            fail();
        }

        assertThat(this.repo.contains(customer), is(true));
    }

    @Test(expected = DuplicateEntityException.class)
    public void testPreventAddingDuplicateFiscalCode() throws DuplicateEntityException {
        Customer a = new CustomerImpl("mred", "Mario", "Rossi", "RSSMRA80A01H199L", LocalDate.of(1980, 1, 1), "mariorossi@gmail.com", "3312468247");
        Customer b = new CustomerImpl("lwhite", "Luca", "Bianchi", "RSSMRA80A01H199L", LocalDate.of(1985, 5, 22), "lucabianchi@gmail.com", "3474853784");

        try {
            this.repo.add(a);
        } catch (DuplicateEntityException e) {
            fail();
        }

        this.repo.add(b);
    }

    @Test(expected = DuplicateEntityException.class)
    public void testPreventAddingDuplicateUserName() throws DuplicateEntityException {
        Customer a = new CustomerImpl("mred", "Mario", "Rossi", "RSSMRA80A01H199H", LocalDate.of(1980, 1, 1), "mariorossi@gmail.com", "3312468247");
        Customer b = new CustomerImpl("mred", "Luca", "Bianchi", "BNCLCU85E22C573T", LocalDate.of(1985, 5, 22), "lucabianchi@gmail.com", "3474853784");

        try {
            this.repo.add(a);
        } catch (DuplicateEntityException e) {
            fail();
        }

        this.repo.add(b);
    }

    @Test
    public void testCanGetExistingCustomerByUserName() throws DuplicateEntityException {
        Customer customer=new CustomerImpl("mred", "Mario", "Rossi", "RSSMRA80A01H199L", LocalDate.of(1980, 1, 1), "mariorossi@gmail.com", "3312468247");
        this.repo.add(customer);
        assertThat(this.repo.getByUserName(customer.getUserName()).isPresent(), is(true));
    }

}
