package gymman.auth;

import java.util.NoSuchElementException;

import gymman.common.DuplicateEntityException;
import gymman.common.MemoryRepository;

public class UserRepositoryImpl extends MemoryRepository<User> implements UserRepository {
	@Override
	public void add(User user) throws DuplicateEntityException {
		if (this.hasUsername(user.getUsername())) {
			User existing = this.getByUsername(user.getUsername());
			if (!existing.getId().equals(user.getId())) {
				throw new DuplicateEntityException(user.toString(), existing.toString());
			}
		}
		
		super.add(user);
	}
	
	@Override
	public User getByUsername(String username) throws NoSuchElementException {
		return this.items.stream()
				.filter(e -> e.getUsername().equals(username))
				.findFirst().get();
	}

	@Override
	public boolean hasUsername(String username) {
		return this.items.stream()
				.filter(e -> e.getUsername().equals(username))
				.findFirst().isPresent();
	}
}
