package gymman.customers.model;

import java.util.Optional;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

// TODO: Auto-generated Javadoc
/**
 * The Class CostumerRepositoryImpl.
 */
public class CustomerRepositoryImpl extends MemoryRepository<CustomerImpl> implements CustomerRepository {

    /* (non-Javadoc)
     * @see model.MemoryRepository#add(model.Entity)
     */
    @Override
    public void add(CustomerImpl customer) throws DuplicateEntityException {
        Optional<CustomerImpl> existing = this.items.stream()
    		.filter(e -> e.getUsername().equals(customer.getUsername()) && !e.getId().equals(customer.getId()))
    		.findFirst();
        if (existing.isPresent()) {
        	throw new DuplicateEntityException(customer.toString(), existing.toString());
        }
        super.add(customer);
    }

    /* (non-Javadoc)
     * @see model.CostumerRepository#getByUsername(java.lang.String)
     */
    @Override
    public Optional<CustomerImpl> getByUsername(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst();
    }

    /* (non-Javadoc)
     * @see model.CostumerRepository#hasUsername(java.lang.String)
     */
    @Override
    public boolean hasUsername(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst().isPresent();
    }

}
