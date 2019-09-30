package gymman.customers;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import gymman.common.Repository;

// TODO: Auto-generated Javadoc
/**
 * The Interface RegistrationRepository.
 */
public interface RegistrationRepository extends Repository<Registration> {

    Optional<Registration> getByUsername(String username);

    List<Registration> getByIDClient(String IDclient);

    boolean hasUsername(String username);

    Collection<Registration> getList();
}
