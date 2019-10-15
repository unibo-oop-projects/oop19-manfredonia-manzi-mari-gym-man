package gymman.customers;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;


/**
 * The Class AdditionalServiceRepositoryImpl.
 */
public class AdditionalServiceRepositoryImpl extends MemoryRepository<AdditionalService> implements AdditionalServiceRepository {

    /**
     * Instantiates a new additional service repository.
     */
    public AdditionalServiceRepositoryImpl() {
        super();
    }

    /**
     * Adds the additional service.
     *
     * @param addService the additional service to add
     * @throws DuplicateEntityException the duplicate entity exception throw if there is an additional service with the same name
     */
    @Override
    public void add(final AdditionalService addService) throws DuplicateEntityException {
        final Optional<AdditionalService> existing = this.items.stream()
            .filter(e -> e.getName().equals(addService.getName()) && !e.getId().equals(addService.getId()))
            .findFirst();
        if (existing.isPresent()) {
            throw new DuplicateEntityException(addService.toString(), existing.toString());
        }
        super.add(addService);
    }

    /**
     * Gets the by name.
     *
     * @param name the name
     * @return the by name
     */
    @Override
    public Optional<AdditionalService> getByName(final String name) {
        return this.items.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst();
    }

    /**
     * Gets the list.
     *
     * @return the list
     */
    @Override
    public List<AdditionalService> getList() {
        return this.items;
    }

    /**
     * Checks for name.
     *
     * @param name the name
     * @return true, if successful
     */
    @Override
    public boolean hasName(final String name) {
        return this.items.stream()
                .filter(e -> e.getName().equals(name))
                .findFirst().isPresent();
    }

    /**
     * Search by name.
     *
     * @param name the name
     * @return the list
     */
    @Override
    public List<AdditionalService> searchByName(final String name) {
        return this.items.stream()
                .filter(e -> e.getName().toLowerCase(Locale.getDefault()).contains(name.toLowerCase(Locale.getDefault())))
                .collect(Collectors.toList());
    }

    /*@Override
    public List<AdditionalService> getByIDClient(String IDclient) {
        return this.items.stream()
                .filter(e -> e.getIDClient().equals(IDclient)).collect(Collectors.toList());
    }*/

}
