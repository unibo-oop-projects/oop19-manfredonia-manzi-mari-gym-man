package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

public class SubscriptionTypeRepositoryImpl extends MemoryRepository<SubscriptionType> implements SubscriptionTypeRepository {

    @Override
    public void add(SubscriptionType subscription) throws DuplicateEntityException {
		Optional<SubscriptionType> existing = this.items.stream()
                .filter(e -> e.getName().equals(subscription.getName()) && !e.getId().equals(subscription.getId()))
                .findFirst();
		if (existing.isPresent()) {
			throw new DuplicateEntityException(subscription.toString(), existing.get().toString());
		}
		super.add(subscription);
	}

    @Override
    public Optional<SubscriptionType> getByName(String name) {
    	 return this.items.stream()
                 .filter(e -> e.getName().equals(name))
                 .findFirst();
    }

    @Override
    public boolean hasName(String name) {
        return this.items.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst().isPresent();
    }

    @Override
    public Collection<SubscriptionType> getItems() {
        return this.items;
    }

    @Override
    public List<SubscriptionType> searchByName(String name) {
        return this.items.stream()
                .filter(e -> e.getName().contains(name))
                .collect(Collectors.toList());
    }
}
