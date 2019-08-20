package model;

// TODO: Auto-generated Javadoc
/**
 * The Class RegistrationRepositoryImpl.
 */
public class RegistrationRepositoryImpl extends MemoryRepository<RegistrationImpl> implements RegistrationRepository {

    /* (non-Javadoc)
     * @see model.MemoryRepository#add(model.Entity)
     */
    public void add(RegistrationImpl registration) throws DuplicateEntityException {
        if (this.hasUsername(registration.getUsername())) {
            RegistrationImpl existing = this.getByUsername(registration.getUsername());
            if (!existing.getId().equals(registration.getId())) {
                throw new DuplicateEntityException(registration.toString(), existing.toString());
            }
        }

        super.add(registration);
    }

 
    /* (non-Javadoc)
     * @see model.RegistrationRepository#getByUsername(java.lang.String)
     */
    @Override
    public RegistrationImpl getByUsername(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst().get();
    }

    /* (non-Javadoc)
     * @see model.RegistrationRepository#hasUsername(java.lang.String)
     */
    @Override
    public boolean hasUsername(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst().isPresent();
    }

}
