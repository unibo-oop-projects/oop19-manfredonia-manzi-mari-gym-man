package gymman.customers;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import gymman.common.BaseEntity;

// TODO: Auto-generated Javadoc
/**
 * The Class RegistrationImpl.
 */
public class RegistrationImpl extends BaseEntity implements Registration {

    /** The username. */
    private String username;
    /** The id. */
    private String ID;

    /** The ID client. */
    private String IDClient;

    /** The ID subscription. */
    private String IDSubscription;

    /** The type. */
    private SubscriptionType type;

    /** The signing date. */
    private LocalDate signingDate;

    /** The duration. */
    private int duration;

    private double discount;

    private List<AdditionalService> additionalService;

    /**
     * Instantiates a new registration impl.
     *
     * @param username the username
     * @param IDClient the ID client
     * @param type the type
     * @param signingDate the start day
     * @param duration the duration
     */
    public RegistrationImpl(String username, String IDClient, SubscriptionType type, LocalDate signingDate, int duration, double discount,List<AdditionalService> additionalService) {
    	this.username = username;
        this.IDClient = IDClient;
        this.type = type;
        this.signingDate = signingDate;
        this.duration = duration;
        this.discount=discount;
        this.additionalService=additionalService;
    }

    /* (non-Javadoc)
     * @see model.Registration#getID()
     */
    @Override
    public String getID() {
        return this.ID;
    }

    /* (non-Javadoc)
     * @see model.Registration#getIDClient()
     */
    @Override
    public String getIDClient() {
        return this.IDClient;
    }

    /* (non-Javadoc)
     * @see model.Registration#getIDSubscription()
     */
    @Override
    public String getIDSubscription() {
        return this.IDSubscription;
    }

    /* (non-Javadoc)
     * @see model.Registration#getType()
     */
    @Override
    public SubscriptionType getType() {
        return this.type;
    }

    /* (non-Javadoc)
     * @see model.Registration#getSigningDate()
     */
    @Override
    public LocalDate getSigningDate() {
        return this.signingDate;
    }

    /* (non-Javadoc)
     * @see model.Registration#getDuration()
     */
    @Override
    public int getDuration() {
        return this.duration;
    }

    /* (non-Javadoc)
     * @see model.Registration#getPrice()
     */
    @Override
    public double getPrice() {
        return this.duration * (this.additionalService.stream().mapToDouble(e->e.getPrice()).sum()+this.type.getUnitPrice()*(1-this.getDiscount()/100));
    }

    /* (non-Javadoc)
     * @see model.Registration#isActive()
     */
    @Override
    public boolean isActive(LocalDate date) {
        Calendar data = Calendar.getInstance(TimeZone.getTimeZone("Europe/Rome"), Locale.ITALY);
        Calendar d = Calendar.getInstance(TimeZone.getTimeZone("Europe/Rome"), Locale.ITALY);
        data.setTime(Date.from(this.getSigningDate().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        System.out.println(data);
        d.setTime(Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant()));
        data.add(Calendar.MONTH, duration );
        System.out.println(data);
        return data.after(d);
    }

    /* (non-Javadoc)
     * @see model.Registration#getUsername()
     */
    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public double getDiscount() {
        return this.discount;
    }

    @Override
    public List<AdditionalService> getAdditionalService() {
        return this.additionalService;
    }


}
