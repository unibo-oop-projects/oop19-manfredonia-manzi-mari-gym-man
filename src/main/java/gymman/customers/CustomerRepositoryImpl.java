package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

public class CustomerRepositoryImpl extends MemoryRepository<Customer> implements CustomerRepository {

    @Override
    public void add(Customer customer) throws DuplicateEntityException {
        Optional<Customer> existing = this.items.stream()
    		.filter(e -> e.getFiscalCode().equals(customer.getFiscalCode()) /*|| e.getUserName().equals(customer.getUserName())*/ && !e.getId().equals(customer.getId()))
    		.findFirst();
        if (existing.isPresent()) {
        	throw new DuplicateEntityException(customer.toString(), existing.toString());
        }
        super.add(customer);
    }

    @Override
    public Optional<Customer> getByFiscalCode(String fiscalCode) {
        return this.items.stream()
                .filter(e -> e.getFiscalCode().equals(fiscalCode))
                .findFirst();
    }

    @Override
    public boolean hasUsername(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst().isPresent();
    }

    @Override
    public Collection<Customer> getItems() {
        return this.items;
    }

    @Override
    public List<Customer> searchByUserName(String userName) {
        return this.items.stream()
                .filter(e -> e.getUsername().contains(userName))
                .collect(Collectors.toList());
    }

    @Override
    public List<Customer> searchByFirstName(String firstName) {
        return this.items.stream()
                .filter(e -> e.getFirstname().contains(firstName))
                .collect(Collectors.toList());
    }

    @Override
    public List<Customer> searchByLastName(String lastName) {
        return this.items.stream()
                .filter(e -> e.getLastname().contains(lastName))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Customer> getByUserName(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst();
    }

}
