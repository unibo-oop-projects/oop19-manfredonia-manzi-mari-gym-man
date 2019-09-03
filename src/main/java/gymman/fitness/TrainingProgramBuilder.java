package gymman.fitness;

import java.util.Date;

public interface TrainingProgramBuilder {

    TrainingProgramBuilderImpl assignClient(Client c);
    TrainingProgramBuilderImpl periodValidationFrom(Date dF);
    TrainingProgramBuilderImpl periodValidationTo(Date dT);
    TrainingProgramBuilderImpl goal(Goal g);
    TrainingProgramBuilderImpl addNewExercise(Exercise e);

    TrainingProgram trainingProgramPlan();


}
