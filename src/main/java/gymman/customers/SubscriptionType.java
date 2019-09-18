package gymman.customers;

import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

// TODO: Auto-generated Javadoc
/**
 * The Class SubscriptionTypeImpl.
 */
public class SubscriptionType extends BaseEntity {

    /** The name. */
    @Getter @Setter private String name;

    /** The description. */
    @Getter @Setter private String description;

    /** The unit price. */
    @Getter @Setter private double unitPrice;



    private SubscriptionType() { }

    @Builder
    public static SubscriptionType of(
        String id,
        String name,
        String description,
        double unitPrice
    ) {
        SubscriptionType subscription = new SubscriptionType();

        if (id != null) {
            subscription.id = id;
        }

        subscription.name = name;
        subscription.description = description;
        subscription.unitPrice = unitPrice;

        return subscription;
    }

}
