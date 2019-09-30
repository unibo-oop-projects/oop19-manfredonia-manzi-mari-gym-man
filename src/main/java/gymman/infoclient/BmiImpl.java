package gymman.infoclient;

import java.time.LocalDate;

import gymman.common.BaseEntity;

public class BmiImpl extends BaseEntity implements Bmi{

    private Double kg;
    private Double altezza;
    private LocalDate data;


    @Override
    public Double getKg() {
        return this.kg;
    }

    @Override
    public Double getAltezza() {
        return this.altezza;
    }

    @Override
    public LocalDate getData() {
        return this.data;
    }


    public BmiImpl(Double kg, Double altezza, LocalDate data) {
        this.altezza = altezza;
        this.kg = kg;
        this.data = data;
    }

}
