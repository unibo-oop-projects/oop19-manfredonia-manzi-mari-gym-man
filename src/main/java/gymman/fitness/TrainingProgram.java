package gymman.fitness;

import java.util.*;

public interface TrainingProgram {

    Client getClient();
    Date getValidFrom();
    Date getValidTo();
    Goal getGoal();
    Set<Exercise> getExercises();
}
