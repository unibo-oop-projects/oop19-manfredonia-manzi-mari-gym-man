package gymman.auth;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import com.google.common.base.Charsets;
import com.google.common.hash.HashCode;
import com.google.common.hash.Hashing;

import gymman.common.BaseEntity;

public class User extends BaseEntity {
	private String username;
	private HashCode password;
	private Set<String> roles;

	private User() { }

	public String getUsername() {
		return this.username;
	}

	public boolean verifyPassword(final String password) {
		return Hashing.sha256().hashString(password, Charsets.UTF_8).equals(this.password); 
	}

	public void setPassword(final String password) {
		this.password = Hashing.sha256().hashString(password, Charsets.UTF_8);
	}

	public Set<String> getRoles() {
		return new HashSet<String>(this.roles);
	}

	public void addRole(final String role) {
		this.roles.add(role);
	}

	@Override
	public String toString() {
		return String.format("User<id='%s' username='%s'>", this.id, this.username);
	}

	public static class Builder {
		private Optional<String> id = Optional.empty();
		private String username;
		private Optional<String> password = Optional.empty(); 
		private Set<String> roles = new HashSet<>();

		public Builder(final String username) {
			this.username = username;
		}

		public Builder withId(final String id) {
			this.id = Optional.of(id);
			return this;
		}

		public Builder password(String password) {
			this.password = Optional.of(password);
			return this;
		}

		public Builder roles(final Set<String> roles) {
			this.roles = new HashSet<>(roles);
			return this;
		}

		public User build() {
			final User user = new User();

			if (this.id.isPresent()) {
				user.id = this.id.get();
			}

			if (this.password.isPresent()) {
				user.setPassword(this.password.get());
			}

			user.username = this.username;
			user.roles = this.roles;
			return user;
		}
	}
}
