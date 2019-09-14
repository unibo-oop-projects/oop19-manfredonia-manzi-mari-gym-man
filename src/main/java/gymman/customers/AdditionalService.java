package gymman.customers;

import gymman.common.Entity;

public interface AdditionalService extends Entity {
    String getName();
    String getDescription();
    Double getPrice();
}
