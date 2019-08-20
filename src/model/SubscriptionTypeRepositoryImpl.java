package model;

// TODO: Auto-generated Javadoc
/**
 * The Class SubscriptionTypeRepositoryImpl.
 */
public class SubscriptionTypeRepositoryImpl extends MemoryRepository<SubscriptionTypeImpl> implements SubscriptionTypeRepository {

    /* (non-Javadoc)
     * @see model.MemoryRepository#add(model.Entity)
     */
    @Override
    public void add(SubscriptionTypeImpl st) throws DuplicateEntityException {
        if (this.hasUsername(st.getUsername())) {
            SubscriptionTypeImpl existing = this.getByUsername(st.getUsername());
            if (!existing.getId().equals(st.getId())) {
                throw new DuplicateEntityException(st.toString(), existing.toString());
            }
        }

        super.add(st);
    }

    /* (non-Javadoc)
     * @see model.SubscriptionTypeRepository#getByUsername(java.lang.String)
     */
    @Override
    public SubscriptionTypeImpl getByUsername(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst().get();
    }

    /* (non-Javadoc)
     * @see model.SubscriptionTypeRepository#hasUsername(java.lang.String)
     */
    @Override
    public boolean hasUsername(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst().isPresent();
    }

}
