package gymman.customer;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.fail;

import org.junit.Before;
import org.junit.Test;

import gymman.common.DuplicateEntityException;
import gymman.customers.AdditionalService;
import gymman.customers.AdditionalServiceImpl;
import gymman.customers.AdditionalServiceRepository;
import gymman.customers.AdditionalServiceRepositoryImpl;

public class AdditionalServiceRepositoryTest {

    AdditionalServiceRepository repo;

    @Before
    public void setUp() throws Exception {
        this.repo = new AdditionalServiceRepositoryImpl();
    }

    @Test
    public void testCanAddAdditionalService() {
        AdditionalService addService=new AdditionalServiceImpl("sauna", "doccia calda", 15);
        try {
            this.repo.add(addService);
        } catch (DuplicateEntityException e) {
            fail();
        }

        assertThat(this.repo.contains(addService), is(true));
    }

    @Test(expected = DuplicateEntityException.class)
    public void testPreventAddingDuplicate() throws DuplicateEntityException {
        AdditionalService a=new AdditionalServiceImpl("sauna", "doccia calda", 15);
        AdditionalService b=new AdditionalServiceImpl("sauna", "rilassarsi", 15);

        try {
            this.repo.add(a);
        } catch (DuplicateEntityException e) {
            fail();
        }

        this.repo.add(b);
    }

    @Test
    public void testCanGetExistingSubscriptionByName() throws DuplicateEntityException {
        AdditionalService addService=new AdditionalServiceImpl("sauna", "doccia calda", 15);
        this.repo.add(addService);
        assertThat(this.repo.getByName(addService.getName()).isPresent(), is(true));
    }
}
