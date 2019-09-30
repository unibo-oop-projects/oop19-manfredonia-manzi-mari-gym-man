package gymman.infoclient;

import java.time.LocalDate;

import gymman.common.Entity;

public interface Bmi extends Entity{


    Double getKg();

    Double getAltezza();

    LocalDate getData();

}
