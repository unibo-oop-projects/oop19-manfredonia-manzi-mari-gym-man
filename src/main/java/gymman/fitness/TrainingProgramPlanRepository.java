package gymman.fitness;

import java.util.*;

import gymman.common.Repository;

public interface TrainingProgramPlanRepository extends Repository<TrainingProgram> {



    /**
     * Gets the by key.
     *
     * @param key the key
     * @return the by training Program
     */
    Optional<TrainingProgram> getByKey(int key);

    Optional<TrainingProgram> getByUsername(String username);

    /**
     * Checks for key.
     *
     * @param key the key
     * @return true, if successful
     */
    boolean thereIsKey(int key);

}
