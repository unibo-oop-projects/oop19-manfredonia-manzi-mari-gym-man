package gymman.fitness;

import java.util.Date;

public interface SimpleWorkoutPlan {

    void setClient(Client c);
    void setInstructor(Instructor c);
    void setPeriodValidationFrom(Date dF);
    void setPeriodValidationTo(Date dT);
    void setGoal(Goal g);
    void setWorkoutDays(int nrDays);
    void addNewExercise(SimpleExercise e);

}
