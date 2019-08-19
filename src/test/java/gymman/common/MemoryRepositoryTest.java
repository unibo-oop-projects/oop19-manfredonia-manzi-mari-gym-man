package gymman.common;

import static org.junit.Assert.*;

import java.util.NoSuchElementException;

import org.junit.Before;
import org.junit.Test;

public class MemoryRepositoryTest {
	public DummyEntity dummy1 = new DummyEntity("123", "foo");
	public DummyEntity dummy1_modified = new DummyEntity("123", "bar");
	public DummyEntity dummy2 = new DummyEntity("456", "foobar");
	
	public MemoryRepository<DummyEntity> repo;
	
	@Before
	public void setUp() throws Exception {
		this.repo = new MemoryRepository<DummyEntity>();
	}

	@Test
	public void testCanSaveEntity() {
		assertEquals(0, this.repo.getCount());
		
		try {
			this.repo.add(dummy1);
		} catch (DuplicateEntityException e) {
			fail();
		}
		assertEquals("123", this.repo.get("123").getId());
		assertTrue(this.repo.contains(dummy1));
		assertTrue(this.repo.containsId("123"));
		assertEquals(1, this.repo.getCount());
	}
	
	@Test
	public void testCanRemoveEntity() {
		try {
			this.repo.add(dummy1);
		} catch (DuplicateEntityException e) {
			fail();
		}
		assertTrue(this.repo.contains(dummy1));
		assertEquals(1, this.repo.getCount());
		
		this.repo.remove(dummy1);
		assertFalse(this.repo.contains(dummy1));
		assertEquals(0, this.repo.getCount());
	}
	
	@Test(expected = NoSuchElementException.class)
	public void testExceptionOnItemNotFound() {
		this.repo.get("123");
	}
	
	@Test
	public void testSavingExistingEntityDoesUpdate() {
		try {
			this.repo.add(dummy1);
		} catch (DuplicateEntityException e) {
			fail();
		}
		
		assertEquals("foo", this.repo.get("123").getName());
		assertEquals(1, this.repo.getCount());
		
		try {
			this.repo.add(dummy1_modified);
		} catch (DuplicateEntityException e) {
			fail();
		}
		
		assertEquals("bar", this.repo.get("123").getName());
		assertEquals(1, this.repo.getCount());
	}
}
