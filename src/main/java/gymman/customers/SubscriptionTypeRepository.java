package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import gymman.common.Repository;

// TODO: Auto-generated Javadoc
/**
 * The Interface SubscriptionTypeRepository.
 */
public interface SubscriptionTypeRepository extends Repository<SubscriptionType> {

    /**
     * Gets the by username.
     *
     * @param username the username
     * @return the by username
     */
    Optional<SubscriptionType> getByName(String name);

    /**
     * Checks for username.
     *
     * @param username the username
     * @return true, if successful
     */
    boolean hasName(String name);

    Collection<SubscriptionType> getItems();

    List<SubscriptionType> searchByName(String name);
}
