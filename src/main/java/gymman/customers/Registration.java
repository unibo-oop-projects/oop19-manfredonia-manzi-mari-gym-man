package gymman.customers;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

// TODO: Auto-generated Javadoc
/**
 * The Class RegistrationImpl.
 */
public class Registration extends BaseEntity {

    /** The username. */
    @Getter @Setter private String username;
    /** The id. */
    @Getter @Setter private String ID;

    /** The ID client. */
    @Getter @Setter private String IDClient;

    /** The ID subscription. */
    @Getter @Setter private String IDSubscription;

    /** The type. */
    @Getter @Setter private SubscriptionType type;

    /** The signing date. */
    @Getter @Setter private LocalDate signingDate;

    /** The duration. */
    @Getter @Setter private int duration;

    @Getter @Setter private double discount;

    @Getter @Setter private List<AdditionalService> additionalService;

    /**
     * Instantiates a new registration impl.
     *
     * @param username the username
     * @param IDClient the ID client
     * @param type the type
     * @param signingDate the start day
     * @param duration the duration
     */
    private Registration() { }

    @Builder
    public static Registration of(
        String id,
        String IDClient,
        SubscriptionType type,
        LocalDate signingDate,
        int duration,
        double discount,
        List<AdditionalService> additionalService,
        String username
    ) {
        Registration registration  = new Registration();

        if (id != null) {
            registration.id = id;
        }

        registration.IDClient = IDClient;
        registration.type = type;
        registration.signingDate = signingDate;
        registration.duration = duration;
        registration.discount = discount;
        registration.additionalService = additionalService;
        registration.username = username;

        return registration;
    }

    public double getPrice() {
        return this.duration * (this.additionalService.stream().mapToDouble(e->e.getPrice()).sum()+this.type.getUnitPrice()*(1-this.getDiscount()/100));
    }

    public boolean isActive(LocalDate date) {
        Calendar data = Calendar.getInstance(TimeZone.getTimeZone("Europe/Rome"), Locale.ITALY);
        Calendar d = Calendar.getInstance(TimeZone.getTimeZone("Europe/Rome"), Locale.ITALY);
        data.setTime(Date.from(this.getSigningDate().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        d.setTime(Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant()));
        data.add(Calendar.MONTH, duration );
        return data.after(d);
    }


}
