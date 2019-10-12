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

    @Getter @Setter private String username;
    @Getter @Setter private String firstname;
    @Getter @Setter private String lastname;
    @Getter @Setter private String fiscalCode;
    @Getter @Setter private LocalDate birthdate;
    @Getter @Setter private String email;
    @Getter @Setter private String telephoneNumber;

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
    ) throws InvalidValueException {
        Customer customer  = new Customer();

        if (id != null) {
            customer.id = id;
        }
        if(!isNameValueValid(firstname)) {
            throw new InvalidValueException("nome");
        }
        if(!isNameValueValid(lastname)) {
            throw new InvalidValueException("cognome");
        }
        if(!isBirthdateValueValid(birthdate)) {
            throw new InvalidValueException("data di nascita");
        }
        if(!isFiscalcodeValueValid(fiscalCode)) {
            throw new InvalidValueException("codice fiscale");
        }
        if(!isEmailValueValid(email)) {
            throw new InvalidValueException("email");
        }
        if(!isTelephoneNumberValueValid(telephoneNumber)) {
            throw new InvalidValueException("numero di telefono");
        }
        customer.firstname = Character.toString(firstname.charAt(0)).toUpperCase()+firstname.substring(1);
        customer.lastname = Character.toString(lastname.charAt(0)).toUpperCase()+lastname.substring(1);
        customer.username = username;
        customer.birthdate = birthdate;
        customer.fiscalCode = fiscalCode;
        customer.email = email;
        customer.telephoneNumber = telephoneNumber;

        return customer;
    }


    private static boolean isNameValueValid(String name) {
        return name.trim().matches("[a-zA-Z]*");
    }

    private static boolean isBirthdateValueValid(LocalDate date) {
        return (date.isBefore(LocalDate.now()) || date.getYear() >= 1900);
    }

    private static boolean isFiscalcodeValueValid(String fiscalcode) {
        return fiscalcode.trim().matches("[a-zA-Z]{6}\\d\\d[a-zA-Z]\\d\\d[a-zA-Z]\\d\\d\\d[a-zA-Z]");
    }

    private static boolean isEmailValueValid(String email) {
        return email.trim().matches("[a-zA-Z0-9._%-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,4}");
    }

    private static boolean isTelephoneNumberValueValid(String telephoneNumber) {
        return telephoneNumber.trim().matches("[0-9]{10}");
    }
}
