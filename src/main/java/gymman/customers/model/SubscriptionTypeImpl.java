package gymman.customers.model;

import gymman.common.BaseEntity;

// TODO: Auto-generated Javadoc
/**
 * The Class SubscriptionTypeImpl.
 */
public class SubscriptionTypeImpl extends BaseEntity implements SubscriptionType {

    /** The username. */
    private String name;

    /** The description. */
    private String description;

    /** The unit price. */
    private double unitPrice;

    /**
     * Instantiates a new subscription type impl.
     *
     * @param ID the id
     * @param username the username
     * @param description the description
     * @param unitPrice the unit price
     */
    public SubscriptionTypeImpl(String ID, String name, String description, double unitPrice) {
        super(ID);
        this.name = name;
        this.description = description;
        this.unitPrice = unitPrice;
    }

    /* (non-Javadoc)
     * @see model.SubscriptionType#getUsername()
     */
    @Override
    public String getName() {
        return this.name;
    }

    /* (non-Javadoc)
     * @see model.SubscriptionType#getDescription()
     */
    @Override
    public String getDescription() {
        return this.description;
    }

    /* (non-Javadoc)
     * @see model.SubscriptionType#getUnitPrice()
     */
    @Override
    public double getUnitPrice() {
        return this.unitPrice;
    }
}
