package gymman.customers.model;

import java.util.Optional;

// TODO: Auto-generated Javadoc
/**
 * The Interface CostumerRepository.
 */
public interface CustomerRepository {

    /**
     * Gets the by username.
     *
     * @param username the username
     * @return the by username
     */
    Optional<CustomerImpl> getByUsername(String username);

    /**
     * Checks for username.
     *
     * @param username the username
     * @return true, if successful
     */
    boolean hasUsername(String username);
}
