package gymman.customers;

import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

// TODO: Auto-generated Javadoc
/**
 * The Class AdditionalService.
 */
public class AdditionalService extends BaseEntity {

    @Getter @Setter private String name;

    @Getter @Setter private String IDClient;

    @Getter @Setter private String description;

    @Getter @Setter private double price;

    private AdditionalService() {}

    @Builder
    public static AdditionalService of(
        String id,
        String name,
        String description,
        double price
    ) {
        AdditionalService service = new AdditionalService();

        if (id != null) {
            service.id = id;
        }

        service.name = name;
        service.description = description;
        service.price = price;

        return service;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s", this.name, this.description,String.valueOf(this.price));
    }

}
