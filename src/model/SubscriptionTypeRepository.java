package model;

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
    SubscriptionTypeImpl getByUsername(String username);

    /**
     * Checks for username.
     *
     * @param username the username
     * @return true, if successful
     */
    boolean hasUsername(String username);
}
