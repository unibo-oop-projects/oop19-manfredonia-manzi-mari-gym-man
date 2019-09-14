package gymman.customers;

import gymman.common.BaseEntity;

public class AdditionalServiceImpl extends BaseEntity implements AdditionalService {

    private final String name;
    private String description;
    private double price;

    public AdditionalServiceImpl(final String name,final String description,final double price) {
        this.name=name;
        this.description=description;
        this.price=price;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getDescription() {
        return this.description;
    }

    @Override
    public Double getPrice() {
        return this.price;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s", this.name, this.description,String.valueOf(this.price));
    }


}
