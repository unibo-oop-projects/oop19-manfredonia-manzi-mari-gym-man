package gymman.fitness;

import java.util.Date;
import gymman.customers.Customer;

/**
 *
 * Builder interface of the {@link TrainingProgramBuilder}.
 * Offers the methods to create a new TrainingProgram
 */

public interface ProgramBuilder {

    /**
     * Method to set the customer of the training program.
     *
     * @param customer : the person who will use this training program
     * @return the builder
     */
     ProgramBuilder customer(Customer customer);


    /**
     * Method to set the training program start date.
     *
     * @param dateFrom : program start day
     * @return the builder
     */
     ProgramBuilder periodValidationFrom(Date dateFrom);


    /**
     * Method to set the training program expire date.
     *
     * @param dateTo : program expire date
     * @return the builder
     */
     ProgramBuilder periodValidationTo(Date dateTo);


    /**
     * Method to set the customer goal.
     *
     * @param exGoal : customer goal to be added to training program
     * @return the builder
     */
     ProgramBuilder goal(Goal exGoal);


    /**
     * Method to add a new exercise to the training program.
     *
     * @param newExercise : exercise to be added
     * @return the builder
     * @throws {@link IllegalStateException} if exercise name already existed
     */
     ProgramBuilder addNewExercise(Exercise newExercise);


    /**
     * Method to build the new Training Program. Check if the necessary fields
     * have been compiled.
     *
     * @return the new builded TrainingProgram
     */
     TrainingProgram buildTrainingProgramPlan();

}
