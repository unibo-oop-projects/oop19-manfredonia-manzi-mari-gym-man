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
import gymman.customers.Registration;
import gymman.customers.RegistrationImpl;
import gymman.customers.RegistrationRepository;
import gymman.customers.RegistrationRepositoryImpl;
import gymman.customers.SubscriptionType;
import gymman.customers.SubscriptionTypeImpl;

public class RegistrationRepositoryTest {

    RegistrationRepository repo;

    @Before
    public void setUp() throws Exception {
        this.repo = new RegistrationRepositoryImpl();
    }

    @Test
    public void testCanAddRegistration() {
        Customer customer=new CustomerImpl("mred", "Mario", "Rossi", "RSSMRA80A01H199L", LocalDate.of(1980, 1, 1), "mariorossi@gmail.com", "3312468247");
        SubscriptionType subscription=new SubscriptionTypeImpl("sala pesi", "tirare su dei chili", 10);
        Registration registration=new RegistrationImpl(customer.getUserName(), customer.getId(), subscription, LocalDate.of(2018, 07, 10), 4, 10, null);
        try {
            this.repo.add(registration);
        } catch (DuplicateEntityException e) {
            fail();
        }

        assertThat(this.repo.contains(registration), is(true));
    }

    @Test
    public void testCanAddRegistrationWithDifferentSubscriptionInTheSamePeriod() {
        Customer customer=new CustomerImpl("mred", "Mario", "Rossi", "RSSMRA80A01H199L", LocalDate.of(1980, 1, 1), "mariorossi@gmail.com", "3312468247");
        SubscriptionType subscriptionA=new SubscriptionTypeImpl("sala pesi", "tirare su dei chili", 10);
        SubscriptionType subscriptionB=new SubscriptionTypeImpl("zumba", "balla", 8);
        Registration registrationA=new RegistrationImpl(customer.getUserName(), customer.getId(), subscriptionA, LocalDate.of(2018, 07, 10), 4, 10, null);
        Registration registrationB=new RegistrationImpl(customer.getUserName(), customer.getId(), subscriptionB, LocalDate.of(2018, 07, 10), 4, 10, null);
        try {
            this.repo.add(registrationA);
            this.repo.add(registrationB);
        } catch (DuplicateEntityException e) {
            fail();
        }

        assertThat(this.repo.contains(registrationB), is(true));
    }

    @Test
    public void testCanGetExistingRegistrationByUsername() throws DuplicateEntityException {
        Customer customer=new CustomerImpl("mred", "Mario", "Rossi", "RSSMRA80A01H199L", LocalDate.of(1980, 1, 1), "mariorossi@gmail.com", "3312468247");
        SubscriptionType subscription=new SubscriptionTypeImpl("sala pesi", "tirare su dei chili", 10);
        Registration registration=new RegistrationImpl(customer.getUserName(), customer.getId(), subscription, LocalDate.of(2018, 7, 10), 4, 10, null);
        this.repo.add(registration);
        assertThat(this.repo.getByUsername(registration.getUsername()).isPresent(), is(true));
    }

    @Test(expected = DuplicateEntityException.class)
    public void testPreventAddingDuplicateRegistrationForTheSameSubscription() throws DuplicateEntityException {
        Customer customer=new CustomerImpl("mred", "Mario", "Rossi", "RSSMRA80A01H199L", LocalDate.of(1980, 1, 1), "mariorossi@gmail.com", "3312468247");
        SubscriptionType subscription=new SubscriptionTypeImpl("sala pesi", "tirare su dei chili", 10);
        Registration a=new RegistrationImpl(customer.getUserName(), customer.getId(), subscription, LocalDate.of(2018, 7, 10), 4, 10, null);
        Registration b=new RegistrationImpl(customer.getUserName(), customer.getId(), subscription, LocalDate.of(2018, 8, 10), 2, 10, null);

        try {
            this.repo.add(a);
        } catch (DuplicateEntityException e) {
            fail();
        }

        this.repo.add(b);
    }

}
