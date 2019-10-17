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
     * Gets the by name.
     *
     * @param name the name
     * @return the by name
     */
    Optional<SubscriptionType> getByName(String name);

    /**
     * Checks for name.
     *
     * @param name the name
     * @return true, if successful
     */
    boolean hasName(String name);

    /**
     * Gets the items.
     *
     * @return the items
     */
    Collection<SubscriptionType> getItems();

    /**
     * Search by name.
     *
     * @param name the name
     * @return the list
     */
    List<SubscriptionType> searchByName(String name);
}
