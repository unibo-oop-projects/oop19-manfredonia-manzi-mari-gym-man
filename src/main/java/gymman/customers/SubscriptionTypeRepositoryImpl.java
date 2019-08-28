package gymman.customers;

import java.util.Collection;
import java.util.Optional;
import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

// TODO: Auto-generated Javadoc
/**
 * The Class SubscriptionTypeRepositoryImpl.
 */
public class SubscriptionTypeRepositoryImpl extends MemoryRepository<SubscriptionTypeImpl> implements SubscriptionTypeRepository {

    /* (non-Javadoc)
     * @see model.MemoryRepository#add(model.Entity)
     */
    @Override
    public void add(SubscriptionTypeImpl subscription) throws DuplicateEntityException {
		Optional<SubscriptionTypeImpl> existing = this.getByName(subscription.getName());
		if (existing.isPresent()) {
			throw new DuplicateEntityException(subscription.toString(), existing.get().toString());
		}
		super.add(subscription);
	}

    /* (non-Javadoc)
     * @see model.SubscriptionTypeRepository#getByUsername(java.lang.String)
     */
    @Override
    public Optional<SubscriptionTypeImpl> getByName(String name) {
    	 return this.items.stream()
                 .filter(e -> e.getName().equals(name))
                 .findFirst();
    }

    /* (non-Javadoc)
     * @see model.SubscriptionTypeRepository#hasUsername(java.lang.String)
     */
    @Override
    public boolean hasName(String name) {
        return this.items.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst().isPresent();
    }

    @Override
    public Collection<SubscriptionTypeImpl> getItems() {
        return this.items;
    }



}
