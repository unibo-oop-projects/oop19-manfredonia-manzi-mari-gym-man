package gymman.customers;

import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

// TODO: Auto-generated Javadoc
/**
 * The Class SubscriptionType.
 */
public final class SubscriptionType extends BaseEntity {


    /**
     * Gets the name.
     *
     * @return the name
     */
    @Getter /**
  * Sets the name.
  *
  * @param name the new name
  */
 @Setter private String name;

    /**
     * Gets the description.
     *
     * @return the description
     */
    @Getter /**
  * Sets the description.
  *
  * @param description the new description
  */
 @Setter private String description;

    /**
     * Gets the unit price.
     *
     * @return the unit price
     */
    @Getter /**
  * Sets the unit price.
  *
  * @param unitPrice the new unit price
  */
 @Setter private double unitPrice;



    /**
     * Instantiates a new subscription type.
     */
    private SubscriptionType() {
        super();
    }

    /**
     * To string.
     * @param id the id of subscription
     * @param name the name of subscription
     * @param description the description of subscription
     * @param unitPrice the monthly price of subscription
     * @return the java.lang. string
     */
    @Builder
    public static SubscriptionType of(
        final String id,
        final String name,
        final String description,
        final double unitPrice
    ) {
        final SubscriptionType subscription = new SubscriptionType();

        if (id != null) {
            subscription.id = id;
        }

        subscription.name = name;
        subscription.description = description;
        subscription.unitPrice = unitPrice;

        return subscription;
    }
}
