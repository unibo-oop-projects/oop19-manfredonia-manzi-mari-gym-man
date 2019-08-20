package model;

// TODO: Auto-generated Javadoc
/**
 * The Interface Repository.
 *
 * @param <T> the generic type
 */
public interface Repository<T extends Entity> {

    /**
     * Adds the.
     *
     * @param entity the entity
     * @throws DuplicateEntityException the duplicate entity exception
     */
    void add(T entity) throws DuplicateEntityException;

    /**
     * Removes the.
     *
     * @param entity the entity
     */
    void remove(T entity);

    /**
     * Contains.
     *
     * @param entity the entity
     * @return true, if successful
     */
    boolean contains(T entity);

    /**
     * Contains id.
     *
     * @param id the id
     * @return true, if successful
     */
    boolean containsId(String id);

    /**
     * Gets the.
     *
     * @param id the id
     * @return the t
     */
    T get(String id);

    /**
     * Gets the count.
     *
     * @return the count
     */
    int getCount();
}
