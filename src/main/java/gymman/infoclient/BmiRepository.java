package gymman.infoclient;

import java.util.List;
import gymman.common.Repository;


public interface BmiRepository  extends Repository<Bmi> {
    List<Bmi> getByCustomerId(String name);

}