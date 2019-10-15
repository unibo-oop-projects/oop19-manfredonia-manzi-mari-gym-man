/*
 *
 */
package gymman.infoclient;

import java.util.List;
import java.util.stream.Collectors;

import gymman.common.MemoryRepository;


/**
 * The Class BmiRepository is Repository for BMI.
 */
public class BmiRepository extends MemoryRepository<Bmi>{


    /**
     * Gets the by customer id.
     *
     * @param customerID the customer ID
     * @return the by customer id
     */
    public List<Bmi> getByCustomerId(final String customerID) {
        return this.items.stream()
                .filter(e -> e.getCustomerid().equals(customerID))
                .collect(Collectors.toList());

    }

}
