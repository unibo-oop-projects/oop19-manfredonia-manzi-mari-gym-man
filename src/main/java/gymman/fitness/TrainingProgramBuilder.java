package gymman.fitness;

import java.util.Date;

import gymman.customers.Customer;

public interface TrainingProgramBuilder {

    TrainingProgramBuilderImpl key(int i);
    TrainingProgramBuilderImpl customer(Customer c);
    TrainingProgramBuilderImpl periodValidationFrom(Date dF);
    TrainingProgramBuilderImpl periodValidationTo(Date dT);
    TrainingProgramBuilderImpl goal(Goal g);
    TrainingProgramBuilderImpl addNewExercise(Exercise e);

    TrainingProgram trainingProgramPlan();


}
