package gymman.auth;

import gymman.common.BaseEntity;

import com.google.common.base.Charsets;
import com.google.common.hash.*;

public class User extends BaseEntity {
	private String username;
	private HashCode password;
	
	public User(String username) {
		this.username = username;
	}
	
	public User(String id, String username) {
		super(id);
		this.username = username;
	}
	
	public String getUsername() {
		return this.username;
	}
	
	public boolean verifyPassword(String password) {
		return Hashing.sha256().hashString(password, Charsets.UTF_8).equals(this.password);
	}
	
	public void setPassword(String password) {
		this.password = Hashing.sha256().hashString(password, Charsets.UTF_8);
	}
	
	@Override
	public String toString() {
		return String.format("User<id='%s' username='%s'>", this.id, this.username);
	}
}
