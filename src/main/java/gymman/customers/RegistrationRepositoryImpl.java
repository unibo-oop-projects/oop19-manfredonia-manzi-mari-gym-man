package gymman.customers;

import java.util.Collection;
import java.util.Optional;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

// TODO: Auto-generated Javadoc
/**
 * The Class RegistrationRepositoryImpl.
 */
public class RegistrationRepositoryImpl extends MemoryRepository<RegistrationImpl> implements RegistrationRepository {

    /* (non-Javadoc)
     * @see model.MemoryRepository#add(model.Entity)
     */
	@Override
	public void add(RegistrationImpl registration) throws DuplicateEntityException {
        Optional<RegistrationImpl> existing = this.items.stream()
    		.filter(e -> e.getUsername().equals(registration.getUsername()))
    		.findFirst();
        if (existing.isPresent() && existing.get().isActive()) {
        	throw new DuplicateEntityException(registration.toString(), existing.toString());
        }

        super.add(registration);
    }


    /* (non-Javadoc)
     * @see model.RegistrationRepository#getByUsername(java.lang.String)
     */
    @Override
    public Optional<RegistrationImpl> getByUsername(String username) {
    	return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst();
    }

    /* (non-Javadoc)
     * @see model.RegistrationRepository#hasUsername(java.lang.String)
     */
    @Override
    public boolean hasUsername(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst().isPresent();
    }


	@Override
	public Collection<RegistrationImpl> getList() {
		return this.items;
	}

}
