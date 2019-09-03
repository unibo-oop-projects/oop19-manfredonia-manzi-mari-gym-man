package gymman.fitness;

import java.util.Date;

public interface Training {

    TrainingProgramBuilder assign(Client c);
    TrainingProgramBuilder periodValidationFrom(Date dF);
    TrainingProgramBuilder periodValidationTo(Date dT);
    TrainingProgramBuilder goal(Goal g);
    TrainingProgramBuilder workoutDays(int nrDays);
    void addNewExercise(SimpleExercise e);

    Training trainingProgramPlan();


}
