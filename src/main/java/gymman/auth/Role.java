package gymman.auth;

import java.util.HashSet;
import java.util.Set;

import gymman.common.BaseEntity;

public class Role extends BaseEntity {
	private String name;
	private String description = "";
	private Set<Permission> permissions = new HashSet<Permission>();
	
	public Role(String name) {
		this.name = name;
	}
	
	public Role(String id, String name) {
		super(id);
		this.name = name;
	}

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
}
