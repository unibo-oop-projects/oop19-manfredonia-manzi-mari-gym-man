package gymman.fitness;

import java.util.*;

public interface TrainingProgram {

    Client getClient();
    Date getValidFrom();
    Date getValidTo();
    Goal getGoal();
    int getWorkoutDays();
    Set<Exercise> getExercises();
}
