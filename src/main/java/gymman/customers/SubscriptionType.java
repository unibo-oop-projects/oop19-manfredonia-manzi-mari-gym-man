package gymman.customers;

import gymman.common.Entity;

// TODO: Auto-generated Javadoc
/**
 * The Interface SubscriptionType.
 */
public interface SubscriptionType extends Entity {

    /**
     * Gets the username.
     *
     * @return the username
     */
    String getName();

    /**
     * Gets the description.
     *
     * @return the description
     */
    String getDescription();

    /**
     * Gets the unit price.
     *
     * @return the unit price
     */
    double getUnitPrice();

}
