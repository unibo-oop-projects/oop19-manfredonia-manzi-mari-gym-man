package gymman.common;

public interface Repository<T extends Entity> {
	void add(T entity) throws DuplicateEntityException;
	void remove(T entity);
	boolean contains(T entity);
	boolean containsId(String id);
	T get(String id);
	int getCount();
}
