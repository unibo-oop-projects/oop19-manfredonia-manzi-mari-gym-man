package gymman.customers;

public class AdditionalServiceImpl implements AdditionalService {

    private final String name;
    private double price;
    
    public AdditionalServiceImpl(final String name,final double price) {
        this.name=name;
        this.price=price;
    }
    
    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getPrice() {
        return this.getPrice();
    }

}
