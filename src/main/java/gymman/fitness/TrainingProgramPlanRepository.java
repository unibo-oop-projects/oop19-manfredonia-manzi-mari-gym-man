package gymman.fitness;

import java.util.*;
import gymman.common.Repository;

/**
 *
 * Interface to offer query operations on {@link TrainingProgram} repository.
 *
 */
public interface TrainingProgramPlanRepository extends Repository<TrainingProgram> {

    /**
     * Search a training program by the key.
     *
     * @param key the key
     * @return the by training Program
     */
    Optional<TrainingProgram> getByUsername(String username);

    /**
     * Search in {@link TrainingProgramPlanReposity} if the
     * {@link TrainingProgram}'s key exists.
     *
     * @param key: the key
     * @return true, if key exists
     */
    boolean thereIsKey(String username);

}
