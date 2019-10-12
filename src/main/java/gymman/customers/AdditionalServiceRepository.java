package gymman.customers;

import java.util.List;
import java.util.Optional;

import gymman.common.Repository;

public interface AdditionalServiceRepository extends Repository<AdditionalService> {

    Optional<AdditionalService> getByName(String name);

    List<AdditionalService> getList();

    boolean hasName(String name);

    List<AdditionalService> getByIDClient(String IDclient);

    List<AdditionalService> searchByName(String name);

}
