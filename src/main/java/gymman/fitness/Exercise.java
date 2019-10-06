package gymman.fitness;

import java.util.*;

import javafx.util.*; // Import Pair class
import lombok.Getter;
import lombok.Setter;

public class Exercise {


    public static class ExerciseBuilder  {

        private String name;
        private Category category;
        private Metric executionMode;

        Exercise exercise = new Exercise();

        public ExerciseBuilder() {

        }

        public ExerciseBuilder name(String name) {
            this.name = name;
            return this;
        }

        public ExerciseBuilder category(Category category) {
            this.category = category;
            return this;
        }

        public ExerciseBuilder executionMetric(Metric executionMetric) {
            this.executionMode = executionMetric;
            return this;
        }

        public Exercise buildExercise() {
            this.exercise.name = this.name;
            this.exercise.category = this.category;
            this.exercise.executionMetric = this.executionMode;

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

    @Getter @Setter private String name;
    @Getter @Setter private Category category;
    @Getter @Setter private Metric executionMetric;
    @Getter @Setter private Set<Pair<Muscle, Integer>> involvedMuscles = new HashSet<>();

    private Exercise() {
         //Constructor is now private.
    }

    /*public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Type getType() {
        return this.category.getType();
    }

    public Metric getExecutionMetric() {
        return executionMode;
    }

    public void setExecutionMetric(Metric executionMode) {
        this.executionMode = executionMode;
    }

    public Set<Pair<Muscle, Integer>> getInvolvedMuscles() {
        return involvedMuscles;
    }

    public void setInvolvedMuscles(Set<Pair<Muscle, Integer>> involvedMuscles) {
        this.involvedMuscles = involvedMuscles;
    } */

    public void addInvolvedMuscle(Muscle m, int percentage) {
        if (this.isMuscleInvolved(m)) {
            throw new IllegalStateException("Muscle already involved");
        }
        this.involvedMuscles.add(new Pair<>(m, percentage));

    }

    public void removeInvolvedMuscle(Muscle m) {
        if (this.isMuscleInvolved(m)) {
            this.involvedMuscles.removeIf(muscle -> this.isMuscleInvolved(m));
        } else {
            throw new IllegalStateException("Muscle not involved");
        }

    }

    private boolean isMuscleInvolved(Muscle muscle) {
        Iterator<Pair<Muscle, Integer>> it = this.involvedMuscles.iterator();
        while (it.hasNext()) {
            if (it.next().getKey().equals(muscle)) {
                return true;
            }
        }
        return false;
    }
}
