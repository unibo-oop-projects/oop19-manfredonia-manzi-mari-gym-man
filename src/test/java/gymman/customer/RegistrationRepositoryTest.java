package gymman.customer;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.fail;

import java.time.LocalDate;

import org.junit.Before;
import org.junit.Test;

import gymman.common.DuplicateEntityException;
import gymman.customers.Customer;
import gymman.customers.Registration;
import gymman.customers.RegistrationRepository;
import gymman.customers.RegistrationRepositoryImpl;
import gymman.customers.SubscriptionType;

public class RegistrationRepositoryTest {

    RegistrationRepository repo;

    @Before
    public void setUp() throws Exception {
        this.repo = new RegistrationRepositoryImpl();
    }

    @Test
    public void testCanAddRegistration() {
        Customer customer = Customer.builder()
                .firstname("Mario")
                .lastname("Rossi")
                .username("mRed")
                .fiscalCode("RSSMRA80A01H199L")
                .birthdate(LocalDate.of(1980, 1, 1))
                .email("mariorossi@gmail.com")
                .telephoneNumber("3312468247")
                .build();
        SubscriptionType subscription = SubscriptionType.builder().name("sala pesi").description("tirare su pesi").build();
        Registration registration = Registration.builder().username(customer.getUsername())
                .id(customer.getId())
                .type(subscription)
                .signingDate(LocalDate.of(2018, 07, 10))
                .duration(4)
                .discount(10)
                .additionalService(null).build();
        try {
            this.repo.add(registration);
        } catch (DuplicateEntityException e) {
            fail();
        }

        assertThat(this.repo.contains(registration), is(true));
    }

    @Test
    public void testCanAddRegistrationWithDifferentSubscriptionInTheSamePeriod() {
        Customer customer = Customer.builder()
                .firstname("Mario")
                .lastname("Rossi")
                .username("mRed")
                .fiscalCode("RSSMRA80A01H199L")
                .birthdate(LocalDate.of(1980, 1, 1))
                .email("mariorossi@gmail.com")
                .telephoneNumber("3312468247")
                .build();
        SubscriptionType subscriptionA = SubscriptionType.builder().name("sala pesi").description("tirare su pesi").build();
        SubscriptionType subscriptionB = SubscriptionType.builder().name("zumba").description("salta e balla").build();
        Registration registrationA = Registration.builder().username(customer.getUsername())
                .id(customer.getId())
                .type(subscriptionA)
                .signingDate(LocalDate.of(2020, 7, 10))
                .duration(4)
                .discount(10)
                .additionalService(null).build();
        Registration registrationB = Registration.builder().username(customer.getUsername())
                .id(customer.getId())
                .type(subscriptionB)
                .signingDate(LocalDate.of(2020, 7, 10))
                .duration(4)
                .discount(10)
                .additionalService(null).build();
        try {
            this.repo.add(registrationB);
        } catch (DuplicateEntityException e) {
            fail();
        }

        assertThat(this.repo.contains(registrationB), is(true));
    }

    @Test
    public void testCanGetExistingRegistrationByUsername() throws DuplicateEntityException {
        Customer customer = Customer.builder()
                .firstname("Mario")
                .lastname("Rossi")
                .username("mRed")
                .fiscalCode("RSSMRA80A01H199L")
                .birthdate(LocalDate.of(1980, 1, 1))
                .email("mariorossi@gmail.com")
                .telephoneNumber("3312468247")
                .build();
        SubscriptionType subscription = SubscriptionType.builder().name("sala pesi").description("tirare su pesi").build();
        Registration registration = Registration.builder().username(customer.getUsername())
                .id(customer.getId())
                .type(subscription)
                .signingDate(LocalDate.of(2018, 7, 10))
                .duration(4)
                .discount(10)
                .additionalService(null).build();
        this.repo.add(registration);
        assertThat(this.repo.getByUsername(registration.getUsername()).isPresent(), is(true));
    }


}
