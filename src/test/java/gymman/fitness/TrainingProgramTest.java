package gymman.fitness;

import java.text.*;
import java.util.*;
import org.junit.*;

public class TrainingProgramTest {

    TrainingProgramBuilder programBuilder = new TrainingProgramBuilderImpl();
    TrainingProgram trainingProgram;
    ExerciseBuilder exerciseBuilder = new ExerciseBuilderImpl();

    @Before
    public void setUp() {
        Exercise ex = exerciseBuilder.name("Ex 1 ")
                                     .executionMetric(ExecutionMetric.withTimer(10))
                                     .category(Category.FULL_BODY)
                                     .getExercise();

        trainingProgram = programBuilder.assignClient(new Client())
                                        .goal(Goal.BUILD_MUSCLE)
                                        .periodValidationFrom(parseDate("2019-04-04"))
                                        .periodValidationTo(parseDate("2019-05-05"))
                                        .addNewExercise(ex)
                                        .trainingProgramPlan();

    }

    @Test(expected = IllegalStateException.class)
    // No exercise to this training Program
    public void failBuildingTrainingProgramTest() {
        TrainingProgramBuilder tpB = new TrainingProgramBuilderImpl();
        TrainingProgram tp = new TrainingProgramImpl();

        tp = tpB.assignClient(new Client())
                .goal(Goal.BUILD_MUSCLE)
                .periodValidationFrom(parseDate("2019-04-04"))
                .periodValidationTo(parseDate("2019-05-05"))
                .trainingProgramPlan();

    }

    @Test(expected = IllegalStateException.class)
    public void incorrectValidationPeriodTest() {
        this.programBuilder.periodValidationTo(parseDate("2019-04-01"));

    }

    @Test(expected = IllegalStateException.class)
    public void addingSameExerciseToProgramTest() {
        Exercise ex = exerciseBuilder.name("Ex 1 ")
                .executionMetric(ExecutionMetric.withTimer(10))
                .category(Category.FULL_BODY)
                .getExercise();
        this.programBuilder.addNewExercise(ex);
    }


    private static Date parseDate(String date) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(date);
        } catch (ParseException e) {
            return null;
        }
     }
}
