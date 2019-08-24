package gymman.auth;

public class PermissionImpl implements Permission {
	private String name;
	private String description;

	public PermissionImpl(String name, String description) {
		this.name = name;
		this.description = description;
	}

	@Override
	public String getName() {
		return this.name;
	}

	@Override
	public String getDescription() {
		return this.description;
	}

	@Override
	public boolean equals(Object other) {
		if (other == this) {
			return true;
		}
		if (!(other instanceof PermissionImpl)) {
			return false;
		}
		return this.name.equals(((PermissionImpl) other).getName());
	}

	@Override
	public int hashCode() {
		return this.name.hashCode();
	}
}
