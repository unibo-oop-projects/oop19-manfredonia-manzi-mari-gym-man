package gymman.infoclient;

import java.time.LocalDateTime;

import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

public class Bmi extends BaseEntity{

    @Getter @Setter private String customerid;
    @Getter @Setter private Double weight;
    @Getter @Setter private Double height;
    @Getter @Setter private LocalDateTime date;

    private Bmi() {}

    @Builder
    public static Bmi of(
            String id,
            String customerid,
            Double weight,
            Double height,
            LocalDateTime date
    ) {
        Bmi bmi = new Bmi();
        if(id!=null) {
            bmi.id = id;
        }
        if(!checkValueWeight(weight)) {
            throw new NumberFormatException("weight");
        }
        if(!checkValueHeight(height)) {
            throw new NumberFormatException("height");
        }
        bmi.customerid = customerid;
        bmi.weight = weight;
        bmi.height = height;
        bmi.date = date;
        return bmi;

    }

    public static boolean checkValueHeight(double height) {
        return ((height > 0.50 ) || (height < 2.40 ));
    }

    public static boolean checkValueWeight(double weight) {
        return ((weight > 20 ) || (weight < 300 ));
    }

    public Double getBmicalc() {
        //BMI Peso * 1.3 / altezza ^ 2.5
        return (getWeight()*1.3)/ Math.pow(getHeight(),2.5);
    }
}
