package gymman.auth;

import gymman.common.Repository;

public interface UserRepository extends Repository<User> {
	User getByUsername(String username);
	boolean hasUsername(String username);
}
