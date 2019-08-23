package gymman.customers.model;

import gymman.common.BaseEntity;

// TODO: Auto-generated Javadoc
/**
 * The Class CostumerImpl.
 */
public class CustomerImpl extends BaseEntity implements Customer {

    /** The username. */
    private String username;

    /**
     * Instantiates a new costumer impl.
     *
     * @param ID the id
     * @param username the username
     * @param myRegistration the my registration
     */
    public CustomerImpl(String ID, String username) {
        super(ID);
        this.username = username;
    }

    /* (non-Javadoc)
     * @see model.Costumer#getUsername()
     */
    @Override
    public String getUsername() {
        return this.username;
    }
}
