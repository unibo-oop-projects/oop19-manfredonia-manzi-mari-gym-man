package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import gymman.common.Repository;

// TODO: Auto-generated Javadoc
/**
 * The Interface RegistrationRepository.
 */
public interface RegistrationRepository extends Repository<Registration> {

    /**
     * Gets the by username.
     *
     * @param username the username
     * @return the by username
     */
    Optional<Registration> getByUsername(String username);

    /**
     * Gets the by ID client.
     *
     * @param IDclient the i dclient
     * @return the by ID client
     */
    List<Registration> getByIDClient(String IDclient);

    /**
     * Checks for username.
     *
     * @param username the username
     * @return true, if successful
     */
    boolean hasUsername(String username);

    /**
     * Gets the list.
     *
     * @return the list
     */
    Collection<Registration> getList();
}
