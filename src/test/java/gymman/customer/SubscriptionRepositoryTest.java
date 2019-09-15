package gymman.customer;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.fail;

import org.junit.Before;
import org.junit.Test;

import gymman.common.DuplicateEntityException;
import gymman.customers.SubscriptionType;
import gymman.customers.SubscriptionTypeImpl;
import gymman.customers.SubscriptionTypeRepository;
import gymman.customers.SubscriptionTypeRepositoryImpl;

public class SubscriptionRepositoryTest {

    SubscriptionTypeRepository repo;

    @Before
    public void setUp() throws Exception {
        this.repo = new SubscriptionTypeRepositoryImpl();
    }

    @Test
    public void testCanAddSubscription() {
        SubscriptionType subscription=new SubscriptionTypeImpl("sala pesi", "tirare su dei chili", 10);
        try {
            this.repo.add(subscription);
        } catch (DuplicateEntityException e) {
            fail();
        }

        assertThat(this.repo.contains(subscription), is(true));
    }

    @Test(expected = DuplicateEntityException.class)
    public void testPreventAddingDuplicate() throws DuplicateEntityException {
        SubscriptionType a=new SubscriptionTypeImpl("sala pesi", "tirare su dei chili", 10);
        SubscriptionType b=new SubscriptionTypeImpl("sala pesi", "tirare su molti chili", 5);

        try {
            this.repo.add(a);
        } catch (DuplicateEntityException e) {
            fail();
        }

        this.repo.add(b);
    }

    @Test
    public void testCanGetExistingSubscriptionByName() throws DuplicateEntityException {
        SubscriptionType subscription=new SubscriptionTypeImpl("sala pesi", "tirare su dei chili", 10);
        this.repo.add(subscription);
        assertThat(this.repo.getByName(subscription.getName()).isPresent(), is(true));
    }

}
