package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import gymman.common.Repository;

public interface SubscriptionTypeRepository extends Repository<SubscriptionType> {

    Optional<SubscriptionType> getByName(String name);

    boolean hasName(String name);

    Collection<SubscriptionType> getItems();

    List<SubscriptionType> searchByName(String name);
}
