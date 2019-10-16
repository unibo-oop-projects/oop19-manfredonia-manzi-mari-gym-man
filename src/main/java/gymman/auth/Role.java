package gymman.auth;

import java.util.HashSet;
import java.util.Set;

import gymman.common.BaseEntity;
import lombok.Builder;
import lombok.Getter;
import lombok.Singular;

public class Role extends BaseEntity {
	@Getter private String name;
	@Getter private String description;
	@Singular Set<Permission> permissions;

	private Role() { }

	public boolean hasPermission(final Permission permission) {
		return this.permissions.contains(permission);
	}

	public void addPermission(final Permission permission) {
		this.permissions.add(permission);
	}

	public void removePermission(final Permission permission) {
		this.permissions.remove(permission);
	}

	public Set<Permission> getPermissions() {
		return new HashSet<Permission>(this.permissions);
	}

	public int getPermissionsCount() {
		return this.permissions.size();
	}

	@Override
	public String toString() {
		return String.format("%s: %s", this.name, this.description);
	}

	@Builder
	public static Role of(
		String id,
		String name,
		String description,
		Set<Permission> permissions
	) {
		final Role role = new Role();

		if (id != null) {
			role.id = id;
		}

		role.name = name;
		role.description = description != null ? description : "";
		role.permissions = new HashSet<>();

		if (permissions != null) {
			role.permissions.addAll(permissions);
		}

		return role;
	}
}
