package gymman.fitness;

public class ExerciseBuilderImpl implements ExerciseBuilder {

    private SimpleExercise exercise = new SimpleExercise();

    @Override
    public ExerciseBuilderImpl name(String name) {
        this.exercise.setName(name);
        return this;
    }

    @Override
    public ExerciseBuilderImpl category(Category category) {
        this.exercise.setCategory(category);
        return this;
    }

    @Override
    public ExerciseBuilderImpl executionMetric(Metric executionMetric) {
        this.exercise.setExecutionMetric(executionMetric);
        return this;

    }

    @Override
    public Exercise getExercise() {
        if(this.exercise.getName() == null) {
            throw new IllegalStateException("Missing exercise denomination");
        }else {
            if(this.exercise.getCategory() == null) {
                throw new IllegalStateException("Missing exercise category");
            }else {
                if(this.exercise.getExecutionMetric() == null) {
                    throw new IllegalStateException("Missing exercise execution metric");
                }else {
                    return this.exercise;
                }
            }
        }
    }


}
