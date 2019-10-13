package gymman.auth;

import java.util.HashSet;
import java.util.Set;

import com.google.common.base.Charsets;
import com.google.common.hash.HashCode;
import com.google.common.hash.Hashing;

import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Singular;

public class User extends BaseEntity {
	@Getter private String username;
	@Getter private HashCode password;
	@Singular private Set<String> roles;

	private User() { }

	public boolean verifyPassword(final String password) {
		return getHash(password).equals(this.password);
	}

	public Set<String> getRoles() {
		return new HashSet<String>(this.roles);
	}

	@Override
	public String toString() {
		return String.format("User<id='%s' username='%s'>", this.id, this.username);
	}

	@Builder
	public static User of(
		String id,
		String username,
		String password,
		HashCode passwordHash,
		Set<String> roles
	) {
		final User user = new User();

		if (id != null) {
			user.id = id;
		}

		if (password != null) {
			if (!isValidPassword(password)) {
				throw new IllegalArgumentException("La password deve contenere almeno 8 caratteri");
			}
			user.setPassword(password);
		}

		if (passwordHash != null) {
			user.password = HashCode.fromBytes(passwordHash.asBytes());
		}

		user.username = username;
		user.roles = new HashSet<>();

		if (roles != null) {
			user.roles.addAll(roles);
		}

		return user;
	}

	private void setPassword(final String password) {
		this.password = getHash(password);
	}

	public static boolean isValidPassword(String password) {
		return password != null
			&& password.trim().length() > 0
			&& password.length() >= 8;
	}

	public static HashCode getHash(String password) {
		return Hashing.sha256().hashString(password, Charsets.UTF_8);
	}
}
