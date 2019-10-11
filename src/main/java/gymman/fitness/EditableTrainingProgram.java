package gymman.fitness;

/**
 * Interface to offer the basic functionalities to edit a {@link TrainingProgram}.
 *
 */
public interface EditableTrainingProgram {


    /**
     * Method to add a new {@link Exercise} to the set.
     *
     * @param newExercise: exercise
     * @throws {@link IllegalStateException} if the exercise name already exists
     *
     */
     void addNewExercise(final Exercise newExercise);


    /**
     * Method to remove by the exercise name an {@link Exercise} from the set.
     *
     * @param name: exercise name
     *
     */
     void removeExercise(final String name);

}
