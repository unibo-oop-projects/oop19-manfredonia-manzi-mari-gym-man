package model;

import java.util.Optional;

// TODO: Auto-generated Javadoc
/**
 * The Class CostumerImpl.
 */
public class CostumerImpl extends BaseEntity implements Costumer {

    /** The username. */
    private String username;

    /** The my registration. */
    private Optional<Registration> myRegistration;

    /**
     * Instantiates a new costumer impl.
     *
     * @param ID the id
     * @param username the username
     * @param myRegistration the my registration
     */
    public CostumerImpl(String ID, String username, Optional<Registration> myRegistration) {
        super(ID);
        this.username = username;
        this.myRegistration = myRegistration;
    }

    /* (non-Javadoc)
     * @see model.Costumer#getUsername()
     */
    @Override
    public String getUsername() {
        return this.username;
    }

    /* (non-Javadoc)
     * @see model.Costumer#getRegistration()
     */
    @Override
    public Optional<Registration> getRegistration() {
        if (this.myRegistration.isPresent()) {
            return this.myRegistration;
        } else {
            return Optional.empty();
        }
    }

}
