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

    @Getter @Setter private String username;

    @Getter @Setter private String ID;

    @Getter @Setter private String IDClient;

    @Getter @Setter private String IDSubscription;

    @Getter @Setter private SubscriptionType type;

    @Getter @Setter private LocalDate signingDate;

    @Getter @Setter private int duration;

    @Getter @Setter private double discount;

    @Getter @Setter private List<AdditionalService> additionalService;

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
    ) throws InvalidValueException {
        Registration registration  = new Registration();

        if (id != null) {
            registration.id = id;
        }
        if(signingDate.isBefore(LocalDate.now())) {
            throw new InvalidValueException("giorno di inizio");
        }
        if(duration==0){
            throw new InvalidValueException("durata");
        }
        if(discount > 100 || discount < 0){
            throw new InvalidValueException("sconto");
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
