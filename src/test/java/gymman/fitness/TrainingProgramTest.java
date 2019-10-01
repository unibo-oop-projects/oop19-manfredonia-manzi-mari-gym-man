package gymman.fitness;

import gymman.fitness.TrainingProgram.TrainingProgramBuilder;
import gymman.fitness.Exercise.ExerciseBuilder;

import java.text.*;
import java.time.LocalDate;
import java.util.*;
import org.junit.*;

public class TrainingProgramTest {

    TrainingProgramBuilder programBuilder = new TrainingProgram.TrainingProgramBuilder(0);
    TrainingProgram trainingProgram;
    ExerciseBuilder exerciseBuilder = new Exercise.ExerciseBuilder();

    @Before
    public void setUp() {
        Exercise ex = exerciseBuilder.name("Ex 1 ")
                                     .executionMetric(ExecutionMetric.withTimer(10))
                                     .category(Category.FULL_BODY)
                                     .buildExercise();
        
        // FIXME CustomerImpl does not exists anymore
        /* trainingProgram = programBuilder.customer(new CustomerImpl("guri123", "Sokol", "Guri",
                                         "GRUSKLMN27Z100P",  LocalDate.of(1998, 5, 5), "sokol@gmail.com", "012365533"))
                                        .goal(Goal.BUILD_MUSCLE)
                                        .periodValidationFrom(parseDate("2019-04-04"))
                                        .periodValidationTo(parseDate("2019-05-05"))
                                        .addNewExercise(ex)
                                        .buildTrainingProgramPlan(); */

    }

    @Test(expected = IllegalStateException.class)
    // Validation from -> Validation To error
    public void failBuildingTrainingProgramTest() {
        TrainingProgramBuilder tpB = new TrainingProgram.TrainingProgramBuilder(0);
        TrainingProgram tp;

        // FIXME CustomerImpl does not exists anymore
        /* tp = tpB.customer(new CustomerImpl("guri123", "Sokol", "Guri",
                "GRUSKLMN27Z100P",  LocalDate.of(1998, 5, 5), "sokol@gmail.com", "012365533"))
                .goal(Goal.BUILD_MUSCLE)
                .periodValidationFrom(parseDate("2019-04-04"))
                .periodValidationTo(parseDate("2019-01-05"))
                .buildTrainingProgramPlan(); */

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
                .buildExercise();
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
