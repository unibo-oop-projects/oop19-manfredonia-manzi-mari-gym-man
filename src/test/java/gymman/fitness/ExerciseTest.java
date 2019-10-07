package gymman.fitness;

import gymman.fitness.Exercise.ExerciseBuilder;
import static org.junit.Assert.*;
import org.junit.*;


public class ExerciseTest {

    private  Exercise exercise;
    private ExerciseBuilder exerciseBuilder = new Exercise.ExerciseBuilder();

    @Before
    public void setUp() {
        exercise = exerciseBuilder
                .name("HelloExercise")
                .category(Category.CARDIO)
                .executionMetric(ExecutionMetric.withTimer(10, 10))
                .buildExercise();
    }


    @Test(expected = IllegalStateException.class)
    public void failBuildingNewExerciseTest() {
        Exercise exerciseF = new Exercise.ExerciseBuilder()
                       .name("abs")
                       .executionMetric(ExecutionMetric.withTimer(10, 10))
                       .buildExercise();
    }

    @Test
    public void successfullyBuildingNewExerciseTest() {
        assertNotNull(exercise);
        assertEquals(exercise.getCategory(), Category.CARDIO);
        assertEquals(exercise.getName(), "HelloExercise");
        /*
         * Will fail because the static class ExecutionMetric will create another object with different
         * address in memory
         */
        assertNotEquals(exercise.getExecutionMetric(), ExecutionMetric.withTimer(10, 10));

        exercise.setName("abs2");
        assertEquals(exercise.getName(), "abs2");

        exercise.setCategory(Category.CORE);
        assertEquals(exercise.getCategory(), Category.CORE);
    }

    @Test
    public void involvedMusclesTest() {

        assertEquals(exercise.getInvolvedMuscles().size(), 0);

        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
        assertNotNull(exercise.getInvolvedMuscles());

        exercise.removeInvolvedMuscle(Muscle.ABDOMINALS);
        assertEquals(exercise.getInvolvedMuscles().size(), 0);
    }

    @Test(expected = IllegalStateException.class)
    public void addingSameInvolvedMuscleToSetTest() {

        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
    }

    @Test(expected = IllegalStateException.class)
    public void removeUninvolvedMuscleTest() {

        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
        exercise.removeInvolvedMuscle(Muscle.ABDUCTORS);
    }


}
