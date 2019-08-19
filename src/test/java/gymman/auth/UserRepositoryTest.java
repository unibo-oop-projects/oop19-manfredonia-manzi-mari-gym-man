package gymman.auth;

import static org.junit.Assert.*;

import java.util.NoSuchElementException;

import org.junit.Before;
import org.junit.Test;

import gymman.common.DuplicateEntityException;

public class UserRepositoryTest {
	public UserRepository repo;
	
	@Before
	public void setUp() throws Exception {
		this.repo = new UserRepositoryImpl();
	}

	@Test
	public void testHasUsernameReturnsFalseWhenUsernameNotFound() {
		assertFalse(this.repo.hasUsername("No One"));
	}
	
	@Test
	public void testHasUsernameReturnsTrueWhenUsernameFound() {
		User user = new User("pippo");
		
		try {
			this.repo.add(user);
		} catch (DuplicateEntityException e) {
			fail();
		}
		
		assertTrue(this.repo.hasUsername("pippo"));
	}
	
	@Test(expected = NoSuchElementException.class)
	public void testErrorWhenGettingNonexistentUsername() {
		this.repo.getByUsername("No One");
	}
	
	@Test
	public void testCanGetUserByUsername() {
		User user = new User("pippo");
		
		try {
			this.repo.add(user);
		} catch (DuplicateEntityException e) {
			fail();
		}
		
		assertEquals("pippo", this.repo.getByUsername("pippo").getUsername());
	}
	
	@Test
	public void testCannotAddUserWithSameUsernameButDifferentId() {
		User user1 = new User("pippo");
		User user2 = new User("pippo");
		
		try {
			this.repo.add(user1);
			this.repo.add(user2);
			fail();
		} catch (DuplicateEntityException e) {
			String message = String.format("Tried to add '%s' but '%s' already exists", user2.toString(), user1.toString());
			assertThat(e.getMessage(), is(message));
		}
		
	}
}
