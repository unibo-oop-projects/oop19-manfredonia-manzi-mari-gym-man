package gymman.auth;

import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.hamcrest.CoreMatchers.*;

import org.junit.Before;
import org.junit.Test;

public class UserTest {

	@Before
	public void setUp() throws Exception {
	}

	@Test
	public void testCanVerifyPassword() {
		User user = User.builder().username("pippo").password("plutopluto").build();

		assertThat(user.verifyPassword("plutopluto"), is(true));
		assertThat(user.verifyPassword("paperino"), is(false));
	}

	@Test
	public void testCanGetRoles() {
		User user = User.builder().username("pippo")
			.password("plutopluto")
			.roles(new HashSet<>(Arrays.asList("role1")))
			.build();

		assertThat(user.getRoles().contains("role1"), is(true));
	}

	@Test
	public void testRolesCollectionCannotBeModifiedExternally() {
		Set<String> buildRoles = new HashSet<>(Arrays.asList("role1", "role2"));

		User user = User.builder().username("pippo")
			.password("plutopluto")
			.roles(buildRoles)
			.build();

		buildRoles.add("role3");

		assertThat(user.getRoles().contains("role3"), is(false));

		Set<String> roles = user.getRoles();
		roles.add("role3");

		assertThat(user.getRoles().contains("role3"), is(false));
	}

	@Test(expected=IllegalArgumentException.class)
	public void testErrorOnInvalidPassword() {
		User.builder()
			.username("pippo")
			.password("abc") // password is not long enough
			.build();
	}
}
