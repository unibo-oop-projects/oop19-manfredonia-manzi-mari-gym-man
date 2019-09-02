package gymman.fitness;

import static org.junit.Assert.*;

import org.junit.Test;

public class ExerciseTest {

    @Test(expected = IllegalStateException.class)
    public void failBuildingNewExerciseTest() {
        ExerciseBuilder exerciseBuilder = new ExerciseBuilderImpl();
        exerciseBuilder.name("abs")
                       .executionMetric(ExecutionMetric.withTimer(10))
                       .getExercise();
    }

    @Test
    public void successfullyBuildingNewExerciseTest() {
        ExerciseBuilder exerciseBuilder = new ExerciseBuilderImpl();
        Exercise exercise = exerciseBuilder.name("abs")
                       .category(Category.CARDIO)
                       .executionMetric(ExecutionMetric.withTimer(10))
                       .getExercise();
        assertNotNull(exercise);
        assertEquals(exercise.getCategory(), Category.CARDIO);
        assertEquals(exercise.getName(), "abs");
        /*
         * Will fail because the static class ExecutionMetric will create another object with different
         * adress in memory
         */
        assertFalse(exercise.getExecutionMetric().equals(ExecutionMetric.withTimer(10)));

        exerciseBuilder.name("abs2");
        assertEquals(exercise.getName(), "abs2");

        exerciseBuilder.category(Category.CORE);
        assertEquals(exercise.getCategory(), Category.CORE);
    }

    @Test
    public void involvedMusclesTest() {
        ExerciseBuilder exerciseBuilder = new ExerciseBuilderImpl();
        Exercise exercise = exerciseBuilder.name("abs")
                       .category(Category.CARDIO)
                       .executionMetric(ExecutionMetric.withTimer(10))
                       .getExercise();

        assertEquals(exercise.getInvolvedMuscles().size(), 0);

        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
        assertNotNull(exercise.getInvolvedMuscles());

        exercise.removeInvolvedMuscle(Muscle.ABDOMINALS);
        assertEquals(exercise.getInvolvedMuscles().size(), 0);
    }

    @Test(expected = IllegalStateException.class)
    public void addingSameInvolvedMuscleToSetTest() {
        ExerciseBuilder exerciseBuilder = new ExerciseBuilderImpl();
        Exercise exercise = exerciseBuilder.name("abs")
                       .category(Category.CARDIO)
                       .executionMetric(ExecutionMetric.withTimer(10))
                       .getExercise();
        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
    }

    @Test(expected = IllegalStateException.class)
    public void removeUninvolvedMuscleTest() {
        ExerciseBuilder exerciseBuilder = new ExerciseBuilderImpl();
        Exercise exercise = exerciseBuilder.name("abs")
                       .category(Category.CARDIO)
                       .executionMetric(ExecutionMetric.withTimer(10))
                       .getExercise();
        exercise.addInvolvedMuscle(Muscle.ABDOMINALS, 10);
        exercise.removeInvolvedMuscle(Muscle.ABDUCTORS);
    }


}
