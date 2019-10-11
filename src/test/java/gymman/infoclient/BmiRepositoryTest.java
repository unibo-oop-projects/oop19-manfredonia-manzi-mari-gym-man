package gymman.infoclient;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.fail;

import java.time.LocalDateTime;
import org.junit.Before;
import org.junit.Test;

import gymman.common.DuplicateEntityException;

public class BmiRepositoryTest {

    BmiRepository repo;

    @Before
    public void setUp() throws Exception{
        this.repo = new BmiRepository();
    }

    /* @Test
    public void testCanAddBmi() {
        Bmi bmi = Bmi.builder()
                .weight(80.2)
                .height(1.80)
                .date(LocalDateTime.of()))
                .build();
        try {
            this.repo.add(bmi);
        } catch (DuplicateEntityException e) {
            fail();
        }
        assertThat(this.repo.contains(bmi), is(true));
    } */


    @Test(expected = DuplicateEntityException.class)
    public void testPreventAddingDuplicateDate() throws DuplicateEntityException {
        Bmi a = Bmi.builder()
                .weight(80.2)
                .height(1.80)
                .date(LocalDateTime.of(2019, 10, 11, 18, 02))
                .build();
        Bmi b = Bmi.builder()
                .weight(90.2)
                .height(0.80)
                .date(LocalDateTime.of(2019, 10, 11, 18, 02))
                .build();
        try {
            this.repo.add(a);
        } catch (DuplicateEntityException e) {
            fail();
        }
        this.repo.add(b);
    }


}

