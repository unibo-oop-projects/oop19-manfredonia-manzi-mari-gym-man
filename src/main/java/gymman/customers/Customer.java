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

    void setUserName(String UserName);

    String getFirstName();

    void setFirstName(String firstName);

    String getLastName();

    void setLastName(String lastName);

    String getFiscalCode();

    void setFiscalCode(String fiscalCode);

    LocalDate getBirthday();

    void setBirthday(LocalDate birthday);

    String getEmail();

    void setEmail(String email);

    String getTelephoneNumber();

    void setTelephoneNumber(String telephoneNumber);



}
