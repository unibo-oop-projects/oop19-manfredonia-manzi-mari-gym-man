package gymman.fitness;

import static org.junit.Assert.*;

import java.util.*;

import org.junit.*;

import gymman.fitness.*;
import gymman.fitness.Category.Type;

public class CategoryTest {

	@Test
	public void categoryNamesTest() {
	    assertFalse(Category.CARDIO.equals("CARDIO"));
	}

	@Test
	public void categoryFitsTypeTest() {
	    assertTrue(Category.CARDIO.getType().equals(Type.ENDURANCE));
	    assertFalse(Category.CARDIO.getType().equals(Type.STRENGTH));
	}

	@Test
	public void getTypeCategories() {
	    List<Category> myCategories = new ArrayList<>();
	    myCategories.add(Category.CARDIO);
	    myCategories.add(Category.CORE);
	    assertTrue(myCategories.equals(Type.ENDURANCE.getCategories()));

	    myCategories.add(Category.FULL_BODY);
	    assertFalse(myCategories.equals(Type.ENDURANCE.getCategories()));

	}

}