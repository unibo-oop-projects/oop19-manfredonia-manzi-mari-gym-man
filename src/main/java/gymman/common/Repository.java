package gymman.common;

import java.util.List;
import java.util.Optional;

public interface Repository<T extends Entity> {
	void add(T entity) throws DuplicateEntityException;
	void remove(T entity);
	boolean contains(T entity);
	boolean containsId(final String id);
	Optional<T> get(final String id);
	List<T> getAll();
	int getCount();
}
