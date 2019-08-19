package gymman.common;

import static org.junit.Assert.*;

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
}
