package gymman.customers;

import java.util.Collection;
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
     * Checks for username.
     *
     * @param username the username
     * @return true, if successful
     */
    boolean hasUsername(String username);

    Collection<Registration> getList();
}
