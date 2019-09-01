package gymman.auth;

import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.junit.Before;
import org.junit.Test;

public class AuthServiceTest {

	public AuthService auth;

	@Before
	public void setUp() throws Exception {
		User user1 = new User.Builder("pippo")
			.withId("123")
			.password("pass")
			.roles(new HashSet<>(Arrays.asList("ROLE_1", "ROLE_2")))
			.build();

		User user2 = new User.Builder("pluto")
			.withId("456")
			.password("pass")
			.roles(new HashSet<>(Arrays.asList("ROLE_2")))
			.build();

		Set<Permission> permissions1 = new HashSet<>(Arrays.asList(
			new PermissionImpl("PERM_1", "foobar 1"),
			new PermissionImpl("PERM_2", "foobar 2")
		));

		Set<Permission> permissions2 = new HashSet<>(Arrays.asList(
			new PermissionImpl("PERM_1", "foobar 1")
		));

		Role role1 = new Role.Builder("ROLE_1")
			.permissions(permissions1)
			.build();

		Role role2 = new Role.Builder("ROLE_2")
			.permissions(permissions2)
			.build();

		UserRepository userRepo = mock(UserRepository.class);
		when(userRepo.get("123")).thenReturn(Optional.of(user1));
		when(userRepo.hasUsername("pippo")).thenReturn(true);
		when(userRepo.getByUsername("pippo")).thenReturn(Optional.of(user1));

		when(userRepo.get("456")).thenReturn(Optional.of(user2));
		when(userRepo.hasUsername("pluto")).thenReturn(true);
		when(userRepo.getByUsername("pluto")).thenReturn(Optional.of(user2));

		RoleRepository roleRepo = mock(RoleRepository.class);
		when(roleRepo.getByName("ROLE_1")).thenReturn(Optional.of(role1));
		when(roleRepo.getByName("ROLE_2")).thenReturn(Optional.of(role2));

		this.auth = new AuthServiceImpl(userRepo, roleRepo);
	}

	@Test
	public void testCanLogin() throws NotLoggedInException, LoginException {
		this.auth.login("pippo", "pass");
		assertTrue(this.auth.isLoggedIn());
		assertThat(this.auth.getLoggedInUser().getUsername(), is("pippo"));
	}

	@Test
	public void testCanLogout() throws LoginException {
		this.auth.login("pippo", "pass");
		assertTrue(this.auth.isLoggedIn());

		this.auth.logout();
		assertFalse(this.auth.isLoggedIn());
	}

	@Test
	public void testLogoutWhenNotLoggedInDoesNothing() {
		this.auth.logout();
		assertFalse(this.auth.isLoggedIn());
	}

	@Test
	public void testLoggedInIsFalseOnStartup() {
		assertFalse(this.auth.isLoggedIn());
	}

	@Test
	public void testCanGetLoggedInUser() throws NotLoggedInException, LoginException {
		this.auth.login("pippo", "pass");
		assertTrue(this.auth.getLoggedInUser() instanceof User);
	}

	@Test(expected = NotLoggedInException.class)
	public void testErrorWhenGettingUserWithoutLoggingIn() throws NotLoggedInException {
		assertFalse(this.auth.isLoggedIn());
		this.auth.getLoggedInUser();
	}

	@Test(expected = LoginException.class)
	public void testErrorWhenLoginWithUnknownUser() throws LoginException {
		this.auth.login("IDontExist", "foobar");
	}

	@Test(expected = LoginException.class)
	public void testErrorWhenWrongPassword() throws LoginException {
		this.auth.login("pippo", "wrongpassword");
	}

	@Test
	public void testCanCheckForPermission() throws LoginException {
		this.auth.login("pippo", "pass");
		Permission perm1 = new PermissionImpl("PERM_1", "foobar");
		Permission perm2 = new PermissionImpl("PERM_2", "foobar");
		Permission perm3 = new PermissionImpl("PERM_3", "foobar");

		assertThat(this.auth.userHasPermission(perm1), is(true));
		assertThat(this.auth.userHasPermission(perm2), is(true));
		assertThat(this.auth.userHasPermission(perm3), is(false));
	}

	@Test
	public void testCanRegisterPermission() throws DuplicatePermissionException {
		Permission perm = new PermissionImpl("perm1", "perm1");
		this.auth.registerPermission(perm);

		assertThat(this.auth.getRegisteredPermissions().contains(perm), is(true));
	}

	@Test(expected = DuplicatePermissionException.class)
	public void testErrorWhenRegisteringSamePermission() throws DuplicatePermissionException {
		Permission perm = new PermissionImpl("perm1", "perm1");
		this.auth.registerPermission(perm);
		this.auth.registerPermission(perm);
	}
}
