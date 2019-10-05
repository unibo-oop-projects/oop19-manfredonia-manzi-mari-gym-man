package gymman.infoclient;

import java.time.LocalDateTime;

import gymman.common.BaseEntity;

public class BmiImpl extends BaseEntity implements Bmi{

    private String customerid;
    private Double weight;
    private Double height;
    private LocalDateTime date;


    @Override
    public Double getWeight() {
        return this.weight;
    }

    @Override
    public Double getHeight() {
        return this.height;
    }

    @Override
    public LocalDateTime getDate() {
        return this.date;
    }

    @Override
    public String getCustomerID() {
        return this.customerid;
    }

    @Override
    public Double getBmicalc() {
        //BMI Peso * 1.3 / altezza ^ 2.5
        return (getWeight()*1.3)/ Math.pow(getHeight(),2.5);
    }

    public BmiImpl(Double weight, Double height, LocalDateTime date, String customerid) {
        this.height = height;
        this.weight = weight;
        this.date = date;
        this.customerid = customerid;
    }

}
