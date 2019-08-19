package gymman.common;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class MemoryRepository<T extends Entity> implements Repository<T> {
	
	protected List<T> items = new ArrayList<T>();
	
	@Override
	public void add(T entity) throws DuplicateEntityException {
		if (this.containsId(entity.getId())) {
			T existing = this.get(entity.getId());
			this.items.remove(existing);
		}
		
		this.items.add(entity);
	}
	
	@Override
	public void remove(T entity) {
		this.items.remove(entity);
	}
	
	@Override
	public boolean contains(T entity) {
		return this.items.contains(entity);
	}
	
	@Override
	public boolean containsId(String id) {
		return this.items.stream().filter(e -> e.getId().equals(id)).findFirst().isPresent();
	}
	
	@Override
	public T get(String id) throws NoSuchElementException {
		return this.items.stream().filter(e -> e.getId().equals(id)).findFirst().get();
	}

	@Override
	public int getCount() {
		return this.items.size();
	}
}
