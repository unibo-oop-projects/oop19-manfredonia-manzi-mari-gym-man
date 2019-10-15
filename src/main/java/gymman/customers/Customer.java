package gymman.customers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

// TODO: Auto-generated Javadoc
/**
 * The Class CostumerImpl.
 */
public final class Customer extends BaseEntity {


    public enum Gender {M,F }

    /**
     * Gets the username.
     *
     * @return the username
     */
    @Getter /**
  * Sets the username.
  *
  * @param username the new username
  */
 @Setter private String username;

    /**
     * Gets the firstname.
     *
     * @return the firstname
     */
    @Getter
 /**
  * Sets the firstname.
  *
  * @param firstname the new firstname
  */
 @Setter private String firstname;

    /**
     * Gets the lastname.
     *
     * @return the lastname
     */
    @Getter
 /**
  * Sets the lastname.
  *
  * @param lastname the new lastname
  */
 @Setter private String lastname;

 @Getter @Setter private Gender gender;


    /**
     * Gets the fiscal code.
     *
     * @return the fiscal code
     */
    @Getter
 /**
  * Sets the fiscal code.
  *
  * @param fiscalCode the new fiscal code
  */


 @Setter private String fiscalCode;

    /**
     * Gets the birthdate.
     *
     * @return the birthdate
     */
    @Getter
 /**
  * Sets the birthdate.
  *
  * @param birthdate the new birthdate
  */
 @Setter private LocalDate birthdate;

    /**
     * Gets the email.
     *
     * @return the email
     */
    @Getter
 /**
  * Sets the email.
  *
  * @param email the new email
  */
 @Setter private String email;

    /**
     * Gets the telephone number.
     *
     * @return the telephone number
     */
    @Getter
 /**
  * Sets the telephone number.
  *
  * @param telephoneNumber the new telephone number
  */
 @Setter private String telephoneNumber;

    /**
     * Instantiates a new customer.
     */
    private Customer() {
        super();
    }

    /**
     * To string.
     *
     * @return the java.lang. string
     */
    @Builder
    public static Customer of(
        final String id,
        final String firstname,
        final String lastname,
        final Gender gender,
        final LocalDate birthdate,
        final String fiscalCode,
        final String email,
        final String telephoneNumber,
        final String username
    ) throws InvalidValueException {
        final Customer customer  = new Customer();

        if (id != null) {
            customer.id = id;
        }
        if (!isNameValid(firstname)) {
            throw new InvalidValueException("nome");
        }
        if (!isNameValid(lastname)) {
            throw new InvalidValueException("cognome");
        }

        if (!isBirthdateValid(birthdate)) {
            throw new InvalidValueException("data di nascita");
        }
        if (!isFiscalcodeValid(fiscalCode)) {
            throw new InvalidValueException("codice fiscale");
        }
        if (!isEmailValid(email)) {
            throw new InvalidValueException("email");
        }
        if (!isTelephoneNumberValid(telephoneNumber)) {
            throw new InvalidValueException("numero di telefono");
        }
        customer.firstname = Character.toString(firstname.charAt(0)).toUpperCase(Locale.getDefault()) + firstname.substring(1);
        customer.lastname = Character.toString(lastname.charAt(0)).toUpperCase(Locale.getDefault()) + lastname.substring(1);
        customer.username = username;
        customer.gender = gender;
        customer.birthdate = birthdate;
        customer.fiscalCode = fiscalCode;
        customer.email = email;
        customer.telephoneNumber = telephoneNumber;

        return customer;
    }

    /**
     * Checks if is name valid.
     *
     * @param name the name
     * @return true, if is name valid
     */
    public static boolean isNameValid(final String name) {
        return name.trim().matches("[a-zA-Z]*");
    }

    /**
     * Checks if is birthdate valid.
     *
     * @param date the date
     * @return true, if is birthdate valid
     */
    public static boolean isBirthdateValid(final String date) {
        final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            final LocalDate parsed = LocalDate.parse(date.trim(), formatter);
            return isBirthdateValid(parsed);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Checks if is birthdate valid.
     *
     * @param date the date
     * @return true, if is birthdate valid
     */
    public static boolean isBirthdateValid(final LocalDate date) {
        return date.isBefore(LocalDate.now()) && date.getYear() >= 1900;
    }

    /**
     * Checks if is fiscalcode valid.
     *
     * @param fiscalcode the fiscalcode
     * @return true, if is fiscalcode valid
     */
    public static boolean isFiscalcodeValid(final String fiscalcode) {
        return fiscalcode.trim().matches("[a-zA-Z]{6}\\d\\d[a-zA-Z]\\d\\d[a-zA-Z]\\d\\d\\d[a-zA-Z]");
    }

    /**
     * Checks if is email valid.
     *
     * @param email the email
     * @return true, if is email valid
     */
    public static boolean isEmailValid(final String email) {
        return email.trim().matches("[a-zA-Z0-9._%-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,4}");
    }

    /**
     * Checks if is telephone number valid.
     *
     * @param telephoneNumber the telephone number
     * @return true, if is telephone number valid
     */
    public static boolean isTelephoneNumberValid(final String telephoneNumber) {
        return telephoneNumber.trim().matches("[0-9]{10}");
    }
}
