package gymman.fitness;

import gymman.fitness.Exercise.ExerciseBuilder;
import static org.junit.Assert.*;
import org.junit.*;

/**
 *
 * Class to test functionalities from {@link Exercise}.
 *
 */
public class ExerciseTest {
    /** uninitalized exercise. Will be initialized on setUp **/
    private  Exercise exercise;
    /** Exercuse builder to build {@link Exercise}**/
    private final ExerciseBuilder exerciseBuilder = new Exercise.ExerciseBuilder();


    /**
     * Method to set a  new {@link Exercise} before executing the tests
     */
    @Before
    public void setUp() {
        exercise = this.exerciseBuilder
                .name("HelloExercise")
                .category(Category.CARDIO)
                .executionMetric(ExecutionMetric.withTimer(10, 10))
                .buildExercise();
    }

    /**
     * Method to test building a new {@link Exercise}.
     * It will fail because informations are missing.
     */
    @Test(expected = IllegalStateException.class)
    public void failBuildingNewExerciseTest() {
    @SuppressWarnings("unused")
    final  Exercise abdominal = new Exercise.ExerciseBuilder()
                       .name("abs")
                       .executionMetric(ExecutionMetric.withTimer(10, 10))
                       .buildExercise();
    }

    /**
     * Method to test building a new {@link Exercise}
     */
    @Test
    public void successfullyBuildingNewExerciseTest() {
        assertNotNull("Exercise initalized", exercise);
        assertEquals("Exercise category is cardio",exercise.getCategory(), Category.CARDIO);
        assertEquals("Exercise name is HelloExercise",exercise.getName(), "HelloExercise");

        exercise.setName("abs2");
        assertEquals("Exercise name is abs2 now", exercise.getName(), "abs2");

        exercise.setCategory(Category.CORE);
        assertEquals("Exercise category is core now",exercise.getCategory(), Category.CORE);
    }


    /**
     * Method to test the involved muscles of a particular {@link Exercise}
     */
    @Test
    public void involvedMusclesTest() {

        assertEquals("There are no  involved muscles", this.exercise.getInvolvedMuscles().size(), 0);
        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
        assertNotNull("There are involved muscles", this.exercise.getInvolvedMuscles());

        exercise.removeInvolvedMuscle(Muscle.ABDOMINALS);
        assertEquals("There are no  involved muscles", this.exercise.getInvolvedMuscles().size(), 0);
    }


    /**
     * Method to test adding the same involved muscle
     * @throws {@link IllegalStateException}
     */
    @Test(expected = IllegalStateException.class)
    public void addingSameInvolvedMuscleToSetTest() {
        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
    }


    /**
     * Method to test removing a muscle that wasn't added before
     * @throws {@link IllegalStateException}
     */
    @Test(expected = IllegalStateException.class)
    public void removeUninvolvedMuscleTest() {

        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
        exercise.removeInvolvedMuscle(Muscle.ABDUCTORS);
    }


}
