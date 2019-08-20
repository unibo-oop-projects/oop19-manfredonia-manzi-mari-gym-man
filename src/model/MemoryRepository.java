package model;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

// TODO: Auto-generated Javadoc
/**
 * The Class MemoryRepository.
 *
 * @param <T> the generic type
 */
public class MemoryRepository<T extends Entity> implements Repository<T> {

    /** The items. */
    protected List<T> items = new ArrayList<T>();

    /* (non-Javadoc)
     * @see model.Repository#add(model.Entity)
     */
    @Override
    public void add(T entity) throws DuplicateEntityException {
        if (this.containsId(entity.getId())) {
            T existing = this.get(entity.getId());
            this.items.remove(existing);
        }

        this.items.add(entity);
    }

    /* (non-Javadoc)
     * @see model.Repository#remove(model.Entity)
     */
    @Override
    public void remove(T entity) {
        this.items.remove(entity);
    }

    /* (non-Javadoc)
     * @see model.Repository#contains(model.Entity)
     */
    @Override
    public boolean contains(T entity) {
        return this.items.contains(entity);
    }

    /* (non-Javadoc)
     * @see model.Repository#containsId(java.lang.String)
     */
    @Override
    public boolean containsId(String id) {
        return this.items.stream().filter(e -> e.getId().equals(id)).findFirst().isPresent();
    }

    /* (non-Javadoc)
     * @see model.Repository#get(java.lang.String)
     */
    @Override
    public T get(String id) throws NoSuchElementException {
        return this.items.stream().filter(e -> e.getId().equals(id)).findFirst().get();
    }

    /* (non-Javadoc)
     * @see model.Repository#getCount()
     */
    @Override
    public int getCount() {
        return this.items.size();
    }
}
