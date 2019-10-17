package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import gymman.common.Repository;

// TODO: Auto-generated Javadoc
/**
 * The Interface CustomerRepository.
 */
public interface CustomerRepository extends Repository<Customer> {

    /**
     * Gets the by user name.
     *
     * @param username the username
     * @return the by user name
     */
    Optional<Customer> getByUserName(String username);

    /**
     * Gets the by fiscal code.
     *
     * @param fiscalCode the fiscal code
     * @return the by fiscal code
     */
    Optional<Customer> getByFiscalCode(String fiscalCode);

    /**
     * Checks for username.
     *
     * @param username the username
     * @return true, if successful
     */
    boolean hasUsername(String username);

    /**
     * Gets the items.
     *
     * @return the items
     */
    Collection<Customer> getItems();

    /**
     * Search by user name.
     *
     * @param userName the user name
     * @return the list
     */
    List<Customer> searchByUserName(String userName);

    /**
     * Search by first name.
     *
     * @param firstName the first name
     * @return the list
     */
    List<Customer> searchByFirstName(String firstName);

    /**
     * Search by last name.
     *
     * @param lastName the last name
     * @return the list
     */
    List<Customer> searchByLastName(String lastName);
}
