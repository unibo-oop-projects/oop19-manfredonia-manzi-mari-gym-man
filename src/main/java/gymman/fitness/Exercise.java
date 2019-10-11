package gymman.fitness;

import java.util.*;

import javafx.util.*; // Import Pair class
import lombok.Getter;
import lombok.Setter;

/**
 * Class to create a new Exercise with all necessary informations.
 * The {@link Exercise} object will be created by {@link ExerciseBuilder}
 *
 */
public class Exercise {
    /** Exercise name **/
    @Getter @Setter private String name;
    /** Exercise category **/
    @Getter @Setter private Category category;
    /** Exercise execution metric. It can be with timer or with repetitions **/
    @Getter @Setter private Metric executionMetric;
    /** Set of the involved muscles from an exercise **/
    @Getter @Setter private Set<Pair<Muscle, Integer>> involvedMuscles = new HashSet<>();

    /**
     * Class to implement an exercise builder. Controlling if all the informations
     * are correct, before building a new exercise.
     *
     */
    public static class ExerciseBuilder implements WorkoutBuilder{
        /** Exercise name **/
        private String name;
        /** Exercise category **/
        private Category category;
        /** Exercise execution metric. It can be with timer or with repetitions **/
        private Metric executionMode;

        @Override
        public ExerciseBuilder name(final String name) {
            this.name = name;
            return this;
        }

        @Override
        public ExerciseBuilder category(final Category category) {
            this.category = category;
            return this;
        }

        @Override
        public ExerciseBuilder executionMetric(final Metric executionMetric) {
            this.executionMode = executionMetric;
            return this;
        }

        @Override
        public Exercise buildExercise() {
            final Exercise exercise = new Exercise();

            exercise.name = this.name;
            exercise.category = this.category;
            exercise.executionMetric = this.executionMode;

            if(exercise.getName() == null) {
                throw new IllegalStateException("Missing exercise denomination");
            }else {
                if(exercise.getCategory() == null) {
                    throw new IllegalStateException("Missing exercise category");
                }else {
                    if(exercise.getExecutionMetric() == null) {
                        throw new IllegalStateException("Missing exercise execution metric");
                    }else {
                        return exercise;
                    }
                }
            }
        }
    }


    private Exercise() {
        /* Constructor is now private. */
    }

    private boolean isMuscleInvolved(final Muscle muscle) {
        final Iterator<Pair<Muscle, Integer>> iterator = this.involvedMuscles.iterator();
        boolean isInvolved = false;
        while (iterator.hasNext()) {
            if (iterator.next().getKey().equals(muscle)) {
                isInvolved = true;
            }
        }
        return isInvolved;
    }


    /**
     * Method to add a new involved muscle
     *
     * @param muscle: the muscle involved
     * @param percentage: integer to show the involved percentage
     *                    of the muscle from [0-100]%
     *
     */
    public void addInvolvedMuscle(final Muscle muscle, final int percentage) {
        if (this.isMuscleInvolved(muscle)) {
            throw new IllegalStateException("Muscle already involved");
        }
        this.involvedMuscles.add(new Pair<>(muscle, percentage));

    }

    /**
     * Method to remove an involved muscle
     *
     * @param muscle: the muscle involved
     * @throws {@link IllegalStateException} if the muscle was not found
     *
     */
    public void removeInvolvedMuscle(final Muscle muscle) {
        if (this.isMuscleInvolved(muscle)) {
            this.involvedMuscles.removeIf(invMuscle -> this.isMuscleInvolved(muscle));
        } else {
            throw new IllegalStateException("Muscle not involved");
        }

    }

}
