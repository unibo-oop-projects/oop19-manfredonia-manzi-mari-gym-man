package gymman.fitness;

public interface ExerciseBuilder {

    ExerciseBuilderImpl name(String name);
    ExerciseBuilderImpl category(Category category);
    ExerciseBuilderImpl executionMetric(Metric executionMetric);

    Exercise getExercise();
}
