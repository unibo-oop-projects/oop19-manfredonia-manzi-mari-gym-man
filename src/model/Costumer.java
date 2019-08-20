package model;

import java.util.Optional;

// TODO: Auto-generated Javadoc
/**
 * The Interface Costumer.
 */
public interface Costumer {

    /**
     * Gets the username.
     *
     * @return the username
     */
    String getUsername();

    /**
     * Gets the registration.
     *
     * @return the registration
     */
    Optional<Registration> getRegistration();

}
