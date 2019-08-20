package gymman.common;

import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;

import org.junit.Before;
import org.junit.Test;

public class BaseEntityTest {

	@Before
	public void setUp() throws Exception {
	}

	@Test
	public void testDefaultConstructorShouldSetId() {
		Entity e = new DummyEntity("pippo");
		// System.out.printf("UUID = %s", e.getId());
		assertTrue(e.getId().length() > 0);
	}
	
	@Test
	public void testCanOverrideId() {
		Entity e = new DummyEntity("123", "pippo");
		// System.out.printf("UUID = %s", e.getId());
		assertEquals("123", e.getId());
	}
	
	@Test
	public void testEquals() {
		Entity a = new DummyEntity("123", "pippo");
		Entity b = new DummyEntity("456", "pluto");
		Entity c = new DummyEntity("123", "pippo");
		Object foo = new Object();
		
		assertThat(a.equals(b), is(false));
		assertThat(a.equals(c), is(true));
		assertThat(a.equals(foo), is(false));
	}
}
