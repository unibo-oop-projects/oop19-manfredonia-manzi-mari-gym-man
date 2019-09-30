package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import gymman.common.Repository;

public interface CustomerRepository extends Repository<Customer> {

    Optional<Customer> getByUserName(String username);

    Optional<Customer> getByFiscalCode(String fiscalCode);

    boolean hasUsername(String username);

    Collection<Customer> getItems();

    List<Customer> searchByUserName(String userName);

    List<Customer> searchByFirstName(String firstName);

    List<Customer> searchByLastName(String lastName);
}
