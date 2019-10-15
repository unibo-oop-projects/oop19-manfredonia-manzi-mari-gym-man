package gymman.infoclient;

import java.util.List;
import java.util.stream.Collectors;

import gymman.common.MemoryRepository;

public class BmiRepository extends MemoryRepository<Bmi>{

    public List<Bmi> getByCustomerId(String customerID) {
        return this.items.stream()
                .filter(e -> e.getCustomerid().equals(customerID))
                .collect(Collectors.toList());

    }

}
