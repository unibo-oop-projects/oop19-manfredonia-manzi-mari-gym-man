package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;


// TODO: Auto-generated Javadoc
/**
 * The Class RegistrationRepositoryImpl.
 */
public class RegistrationRepositoryImpl extends MemoryRepository<Registration> implements RegistrationRepository {

	@Override
	public void add(Registration registration) throws DuplicateEntityException {
        List<Registration> existing = this.items.stream()
                .filter(e -> e.getIDClient().equals(registration.getIDClient()) && !e.getId().equals(registration.getId())).collect(Collectors.toList());
        List<Boolean> activeRegistration=existing.stream().filter(e->e.getType().equals(registration.getType())).map(e->e.isActive(registration.getSigningDate())).collect(Collectors.toList());
        if (!existing.isEmpty() && activeRegistration.contains(true)) {
        	throw new DuplicateEntityException(registration.toString(), existing.toString());
        }
        super.add(registration);
    }

    @Override
    public Optional<Registration> getByUsername(String username) {
    	return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst();
    }

    @Override
    public boolean hasUsername(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst().isPresent();
    }

	@Override
	public Collection<Registration> getList() {
		return this.items;
	}

    @Override
    public List<Registration> getByIDClient(String IDclient) {
        return this.items.stream()
                .filter(e -> e.getIDClient().equals(IDclient)).collect(Collectors.toList());
    }

}
