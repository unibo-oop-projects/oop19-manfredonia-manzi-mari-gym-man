package gymman.customers;

import java.util.Collection;

import java.util.Optional;


import gymman.common.Repository;

// TODO: Auto-generated Javadoc
/**
 * The Interface SubscriptionTypeRepository.
 */
public interface SubscriptionTypeRepository extends Repository<SubscriptionTypeImpl> {

    /**
     * Gets the by username.
     *
     * @param username the username
     * @return the by username
     */
    Optional<SubscriptionTypeImpl> getByName(String name);

    /**
     * Checks for username.
     *
     * @param username the username
     * @return true, if successful
     */
    boolean hasName(String name);

    Collection<SubscriptionTypeImpl> getItems();
}
