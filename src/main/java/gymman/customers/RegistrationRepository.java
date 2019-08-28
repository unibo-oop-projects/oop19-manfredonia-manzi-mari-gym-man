package gymman.customers;

import java.util.Collection;
import java.util.Optional;

// TODO: Auto-generated Javadoc
/**
 * The Interface RegistrationRepository.
 */
public interface RegistrationRepository {

    /**
     * Gets the by username.
     *
     * @param username the username
     * @return the by username
     */
    Optional<RegistrationImpl> getByUsername(String username);

    /**
     * Checks for username.
     *
     * @param username the username
     * @return true, if successful
     */
    boolean hasUsername(String username);

    Collection<RegistrationImpl> getList();
}
