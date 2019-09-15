package gymman.customers;

import java.time.LocalDate;

import gymman.common.Entity;

// TODO: Auto-generated Javadoc
/**
 * The Interface Costumer.
 */
public interface Customer extends Entity {

    /**
     * Gets the username.
     *
     * @return the username
     */
    String getUserName();

    String getFirstName();

    String getLastName();

    String getFiscalCode();

    LocalDate getBirthday();

    String getEmail();

    String getTelephoneNumber();



}
