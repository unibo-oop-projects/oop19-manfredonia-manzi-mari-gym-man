package gymman.auth;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class AuthService {
	private UserRepository userRepo;
	private RoleRepository roleRepo;

	private Optional<User> user;
	private boolean loggedIn = false;

	public AuthService(UserRepository userRepo, RoleRepository roleRepo) {
		this.userRepo = userRepo;
		this.roleRepo = roleRepo;
	}

	public void login(String username, String password) throws LoginException {
		Optional<User> user = this.userRepo.getByUsername(username);
		if (!user.isPresent()) {
			throw new LoginException(String.format("User '%s' not found", username));
		}

		if (!user.get().verifyPassword(password)) {
			throw new LoginException(String.format("Invalid password for user '%s'", username));
		}

		this.user = user;
		this.loggedIn = true;
	}

	public void logout() {
		this.user = Optional.empty();
		this.loggedIn = false;
	}

	public boolean isLoggedIn() {
		return this.loggedIn;
	}

	public User getLoggedInUser() throws NotLoggedInException {
		if (!this.loggedIn) {
			throw new NotLoggedInException();
		}
		return this.user.get();
	}

	public Set<Permission> getUserPermissions() {
		if (!this.loggedIn) {
			return new HashSet<>();
		}

		return this.user.get().getRoles().stream()
			.map(e -> this.roleRepo.getByName(e))
			.filter(e -> e.isPresent())
			.map(e -> e.get())
			.flatMap(e -> e.getPermissions().stream())
			.collect(Collectors.toSet());
	}

	public boolean userHasPermission(Permission permission) {
		if (!this.isLoggedIn()) {
			return false;
		}

		return this.getUserPermissions().contains(permission);
	}
}
