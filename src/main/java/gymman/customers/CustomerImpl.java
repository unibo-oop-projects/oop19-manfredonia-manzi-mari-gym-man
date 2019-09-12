package gymman.customers;

import java.time.LocalDate;

import gymman.common.BaseEntity;

// TODO: Auto-generated Javadoc
/**
 * The Class CostumerImpl.
 */
public class CustomerImpl extends BaseEntity implements Customer {

    /** The username. */
    private String userName;
    private String firstName;
    private String lastName;
    private String fiscalCode;
    private LocalDate birthday;
    private String email;
    private String telephoneNumber;


    /**
     * Instantiates a new costumer impl.
     *
     * @param username the username
     * @param myRegistration the my registration
     */
    public CustomerImpl(String userName,String firstName,String lastName,
                        String fiscalCode,LocalDate birthday,
                        String email,String telephoneNumber) {
        this.userName=userName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.fiscalCode = fiscalCode;
        this.birthday = birthday;
        this.email = email;
        this.telephoneNumber = telephoneNumber;

    }

    /* (non-Javadoc)
     * @see model.Costumer#getUsername()
     */
    @Override
    public String getUserName() {
        return this.userName;
    }

    @Override
    public String getFirstName() {
        return this.firstName;
    }

    @Override
    public String getLastName() {
        return this.lastName;
    }

    @Override
    public String getFiscalCode() {
        return this.fiscalCode;
    }

    @Override
    public LocalDate getBirthday() {
        return this.birthday;
    }

    @Override
    public String getEmail() {
        return this.email;
    }

    @Override
    public String getTelephoneNumber() {
        return this.telephoneNumber;
    }
}
