package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import gymman.common.Repository;

// TODO: Auto-generated Javadoc
/**
 * The Interface CostumerRepository.
 */
public interface CustomerRepository extends Repository<Customer> {

    /**
     * Gets the by username.
     *
     * @param username the username
     * @return the by username
     */
    Optional<Customer> getByUserName(String username);

    Optional<Customer> getByFiscalCode(String fiscalCode);

    /**
     * Checks for username.
     *
     * @param username the username
     * @return true, if successful
     */
    boolean hasUsername(String username);

    Collection<Customer> getItems();

    List<Customer> searchByUserName(String userName);

    List<Customer> searchByFirstName(String firstName);

    List<Customer> searchByLastName(String lastName);
}
