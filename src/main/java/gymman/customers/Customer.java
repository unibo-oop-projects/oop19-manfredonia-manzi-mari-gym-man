package gymman.customers;

import java.time.LocalDate;
import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

// TODO: Auto-generated Javadoc
/**
 * The Class CostumerImpl.
 */
public class Customer extends BaseEntity {

    /** The username. */
    @Getter @Setter private String username;
    @Getter @Setter private String firstname;
    @Getter @Setter private String lastname;
    @Getter @Setter private String fiscalCode;
    @Getter @Setter private LocalDate birthdate;
    @Getter @Setter private String email;
    @Getter @Setter private String telephoneNumber;


    /**
     * Instantiates a new costumer impl.
     *
     * @param username the username
     * @param myRegistration the my registration
     */

    private Customer() { }

    @Builder
    public static Customer of(
        String id,
        String firstname,
        String lastname,
        LocalDate birthdate,
        String fiscalCode,
        String email,
        String telephoneNumber,
        String username
    ) {
        Customer customer  = new Customer();

        if (id != null) {
            customer.id = id;
        }

        customer.firstname = firstname;
        customer.lastname = lastname;
        customer.birthdate = birthdate;
        customer.fiscalCode = fiscalCode;
        customer.email = email;
        customer.telephoneNumber = telephoneNumber;
        customer.username = username;

        return customer;
    }



}
