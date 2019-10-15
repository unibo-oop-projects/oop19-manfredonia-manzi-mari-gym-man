package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

public class SubscriptionTypeRepositoryImpl extends MemoryRepository<SubscriptionType> implements SubscriptionTypeRepository {

    public SubscriptionTypeRepositoryImpl() {
        super();
    }

    @Override
    public void add(final SubscriptionType subscription) throws DuplicateEntityException {
        final Optional<SubscriptionType> existing = this.items.stream()
                .filter(e -> e.getName().equals(subscription.getName()) && !e.getId().equals(subscription.getId()))
                .findFirst();
        if (existing.isPresent()) {
            throw new DuplicateEntityException(subscription.toString(), existing.get().toString());
        }
        super.add(subscription);
    }

    @Override
    public Optional<SubscriptionType> getByName(final String name) {
         return this.items.stream()
                 .filter(e -> e.getName().equals(name))
                 .findFirst();
    }

    @Override
    public boolean hasName(final String name) {
        return this.items.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst().isPresent();
    }

    @Override
    public Collection<SubscriptionType> getItems() {
        return this.items;
    }

    @Override
    public List<SubscriptionType> searchByName(final String name) {
        return this.items.stream()
                .filter(e -> e.getName().toLowerCase(Locale.getDefault()).contains(name.toLowerCase(Locale.getDefault())))
                .collect(Collectors.toList());
    }
}
