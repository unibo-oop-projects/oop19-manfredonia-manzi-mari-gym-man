package gymman.customers.model;

import java.time.LocalDate;

// TODO: Auto-generated Javadoc
/**
 * The Interface Registration.
 */
public interface Registration {

    /**
     * Gets the username.
     *
     * @return the username
     */
    String getUsername();
    /**
     * Gets the id.
     *
     * @return the id
     */
    String getID();

    /**
     * Gets the ID client.
     *
     * @return the ID client
     */
    String getIDClient();

    /**
     * Gets the ID subscription.
     *
     * @return the ID subscription
     */
    String getIDSubscription();

    /**
     * Gets the type.
     *
     * @return the type
     */
    SubscriptionType getType();

    /**
     * Gets the signing date.
     *
     * @return the signing date
     */
    LocalDate getSigningDate();

    /**
     * Gets the duration.
     *
     * @return the duration
     */
    int getDuration();

    /**
     * Gets the price.
     *
     * @return the price
     */
    double getPrice();

    double getDiscount();

    /**
     * Checks if is active.
     *
     * @return true, if is active
     */
    boolean isActive();


}
