package gymman.infoclient;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import gymman.common.MemoryRepository;

public class BmiRepositoryImpl extends MemoryRepository<Bmi> implements BmiRepository{

    @Override
    public List<Bmi> getByCustomerId(String customerID) {
        return this.items.stream()
                .filter(e -> e.getCustomerID().equals(customerID))
                .collect(Collectors.toList());

    }

}
