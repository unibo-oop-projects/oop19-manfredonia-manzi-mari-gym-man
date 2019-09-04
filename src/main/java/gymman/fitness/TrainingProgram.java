package gymman.fitness;

import java.util.*;

import gymman.common.Entity;
import gymman.customers.Customer;

public interface TrainingProgram extends Entity{

    int getKey();
    Customer getCustomer();
    Date getValidFrom();
    Date getValidTo();
    Goal getGoal();
    Set<Exercise> getExercises();
}
