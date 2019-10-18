package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

/**
 * The Class CustomerRepositoryImpl.
 */
public final class CustomerRepositoryImpl extends MemoryRepository<Customer> implements CustomerRepository {

    /**
     * Instantiates a new customer repository.
     */
    public CustomerRepositoryImpl() {
        super();
    }

    @Override
    public void add(final Customer customer) throws DuplicateEntityException {
        final Optional<Customer> existing = this.items.stream()
                .filter(e -> e.getFiscalCode().equals(customer.getFiscalCode()) && !e.getId().equals(customer.getId()))
                .findFirst();
        if (existing.isPresent()) {
            throw new DuplicateEntityException(customer.toString(), existing.toString());
        }
        super.add(customer);
    }

    @Override
    public Optional<Customer> getByFiscalCode(final String fiscalCode) {
        return this.items.stream()
                .filter(e -> e.getFiscalCode().equals(fiscalCode))
                .findFirst();
    }

    @Override
    public boolean hasUsername(final String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst().isPresent();
    }

    @Override
    public Collection<Customer> getItems() {
        return this.items;
    }

    @Override
    public List<Customer> searchByUserName(final String userName) {
        return this.items.stream()
                .filter(e -> e.getUsername().toLowerCase(Locale.getDefault()).contains(userName.toLowerCase(Locale.getDefault())))
                .collect(Collectors.toList());
    }

    @Override
    public List<Customer> searchByFirstName(final String firstName) {
        return this.items.stream()
                .filter(e -> e.getFirstname().toLowerCase(Locale.getDefault()).contains(firstName.toLowerCase(Locale.getDefault())))
                .collect(Collectors.toList());
    }

    @Override
    public List<Customer> searchByLastName(final String lastName) {
        return this.items.stream()
                .filter(e -> e.getLastname().toLowerCase(Locale.getDefault()).contains(lastName.toLowerCase(Locale.getDefault())))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Customer> getByUserName(final String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst();
    }

}
