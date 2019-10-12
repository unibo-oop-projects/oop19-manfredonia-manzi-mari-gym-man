package gymman.customers;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

public class AdditionalServiceRepositoryImpl extends MemoryRepository<AdditionalService> implements AdditionalServiceRepository {

    @Override
    public void add(AdditionalService addService) throws DuplicateEntityException {
        Optional<AdditionalService> existing = this.items.stream()
            .filter(e -> e.getName().equals(addService.getName()) && !e.getId().equals(addService.getId()))
            .findFirst();
        if (existing.isPresent()) {
            throw new DuplicateEntityException(addService.toString(), existing.toString());
        }
        super.add(addService);
    }

    @Override
    public Optional<AdditionalService> getByName(String name) {
        return this.items.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst();
    }

    @Override
    public List<AdditionalService> getList() {
        return this.items;
    }

    @Override
    public boolean hasName(String name) {
        return this.items.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst().isPresent();
    }

    @Override
    public List<AdditionalService> searchByName(String name) {
        return this.items.stream()
                .filter(e -> e.getName().contains(name))
                .collect(Collectors.toList());
    }

    @Override
    public List<AdditionalService> getByIDClient(String IDclient) {
        return this.items.stream()
                .filter(e -> e.getIDClient().equals(IDclient)).collect(Collectors.toList());
    }

}
