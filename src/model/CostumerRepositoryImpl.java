package model;

// TODO: Auto-generated Javadoc
/**
 * The Class CostumerRepositoryImpl.
 */
public class CostumerRepositoryImpl extends MemoryRepository<CostumerImpl> implements CostumerRepository {

    /* (non-Javadoc)
     * @see model.MemoryRepository#add(model.Entity)
     */
    @Override
    public void add(CostumerImpl costumer) throws DuplicateEntityException {
        if (this.hasUsername(costumer.getUsername())) {
            CostumerImpl existing = this.getByUsername(costumer.getUsername());
            if (!existing.getId().equals(costumer.getId())) {
                throw new DuplicateEntityException(costumer.toString(), existing.toString());
            }
        }

        super.add(costumer);
    }

    /* (non-Javadoc)
     * @see model.CostumerRepository#getByUsername(java.lang.String)
     */
    @Override
    public CostumerImpl getByUsername(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst().get();
    }

    /* (non-Javadoc)
     * @see model.CostumerRepository#hasUsername(java.lang.String)
     */
    @Override
    public boolean hasUsername(String username) {
        return this.items.stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst().isPresent();
    }

}
