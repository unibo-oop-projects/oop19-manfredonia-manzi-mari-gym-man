package gymman.auth;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import gymman.common.BaseEntity;

public class Role extends BaseEntity {
	private String name;
	private String description;
	private Set<Permission> permissions;

	private Role() { }

	public String getName() {
		return this.name;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean hasPermission(Permission permission) {
		return this.permissions.contains(permission);
	}

	public void addPermission(Permission permission) {
		this.permissions.add(permission);
	}

	public void removePermission(Permission permission) {
		this.permissions.remove(permission);
	}

	public Set<Permission> getPermissions() {
		return new HashSet<Permission>(this.permissions);
	}

	public int getPermissionsCount() {
		return this.permissions.size();
	}

	public static class Builder {
		private Optional<String> id = Optional.empty();
		private String name;
		private String description = "";
		private Set<Permission> permissions = new HashSet<Permission>();

		public Builder(String name) {
			this.name = name;
		}

		public Builder withId(String id) {
			this.id = Optional.of(id);
			return this;
		}

		public Builder description(String description) {
			this.description = description;
			return this;
		}

		public Builder permissions(Set<Permission> permissions) {
			this.permissions = permissions;
			return this;
		}

		public Role build() {
			Role role = new Role();

			if (this.id.isPresent()) {
				role.id = this.id.get();
			}

			role.name = this.name;
			role.description = this.description;
			role.permissions = this.permissions;
			return role;
		}
	}

}
