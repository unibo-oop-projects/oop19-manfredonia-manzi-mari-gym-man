package gymman.customers;

import java.time.LocalDate;
import java.util.Optional;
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

    private CustomerImpl() {
        // TODO Auto-generated constructor stub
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

    @Override
    public void setUserName(String UserName) {
        this.userName = userName;
    }

    @Override
    public void setEmail(String email) {
        this.email=email;
    }

    @Override
    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }

    @Override
    public void setFirstName(String firstName) {
        this.firstName = firstName;

    }

    @Override
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public void setFiscalCode(String fiscalCode) {
        this.fiscalCode = fiscalCode;

    }

    @Override
    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public static class Builder {
        private Optional<String> id = Optional.empty();
        private String userName;
        private String firstName;
        private String lastName;
        private LocalDate birthday;
        private String fiscalCode;
        private String email;
        private String telephoneNumber;

        public Builder(final String firstName,final String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public Builder withId(final String id) {
            this.id = Optional.of(id);
            return this;
        }

        public Builder fiscalCode(final String fiscalCode) {
            this.fiscalCode = fiscalCode;
            return this;
        }

        public Builder birthday(final LocalDate birthday) {
            this.birthday = birthday;
            return this;
        }

        public Builder email(final String email) {
            this.email = email;
            return this;
        }

        public Builder telephoneNumber(final String telephoneNumber) {
            this.telephoneNumber = telephoneNumber;
            return this;
        }

        public Builder username(final String username) {
            this.userName = username;
            return this;
        }

        public CustomerImpl build() {
            CustomerImpl customer = new CustomerImpl();

            if (this.id.isPresent()) {
                customer.id = this.id.get();
            }

            customer.firstName = this.firstName;
            customer.lastName = this.lastName;
            customer.userName = this.userName;
            customer.birthday = this.birthday;
            customer.email = this.email;
            customer.telephoneNumber = this.telephoneNumber;
            customer.fiscalCode = this.fiscalCode;
            customer.userName = this.userName;
            return customer;
        }
    }
}
