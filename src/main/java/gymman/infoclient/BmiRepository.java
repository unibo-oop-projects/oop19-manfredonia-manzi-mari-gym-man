package gymman.infoclient;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

public class BmiRepository extends MemoryRepository<Bmi>{


    @Override
    public void add(Bmi bmi) throws DuplicateEntityException {
        Optional<Bmi> existing = this.items.stream()
                .filter(e -> !(e.getId().equals(bmi.getId()))).findFirst();
        if(existing.isPresent()) {
            throw new DuplicateEntityException(bmi.toString(),existing.get().toString());
        }
        super.add(bmi);
    }

    public List<Bmi> getByCustomerId(String customerID) {
        return this.items.stream()
                .filter(e -> e.getCustomerid().equals(customerID))
                .collect(Collectors.toList());

    }

}
