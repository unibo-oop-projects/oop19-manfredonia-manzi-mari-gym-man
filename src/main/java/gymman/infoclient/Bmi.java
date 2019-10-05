package gymman.infoclient;

import java.time.LocalDateTime;

import gymman.common.Entity;

public interface Bmi extends Entity{



    Double getWeight();

    Double getHeight();

    LocalDateTime getDate();

    String getCustomerID();

    Double getBmicalc();
}
