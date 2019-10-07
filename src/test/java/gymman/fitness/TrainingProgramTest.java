package gymman.fitness;

import gymman.customers.Customer;
import gymman.customers.InvalidValueException;

import static org.junit.Assert.*;

import java.time.LocalDate;
import org.junit.*;

public class TrainingProgramTest {

        private TrainingProgram trainingProgram;
        private Customer customer;

        private Exercise ex1, ex2, ex3, ex4, ex5;

        @Before
        public void setUp() throws InvalidValueException {
        ex1 = new Exercise.ExerciseBuilder().name("first")
                .executionMetric(ExecutionMetric.withTimer(10, 10))
                .category(Category.FULL_BODY).buildExercise();

        ex2 = new Exercise.ExerciseBuilder().name("second")
                .executionMetric(ExecutionMetric.withTimer(10, 10))
                .category(Category.FULL_BODY).buildExercise();

        ex3 = new Exercise.ExerciseBuilder().name("third")
                .executionMetric(ExecutionMetric.withTimer(10, 10))
                .category(Category.FULL_BODY).buildExercise();

        ex4 = new Exercise.ExerciseBuilder().name("fourth")
                .executionMetric(ExecutionMetric.withTimer(10, 10))
                .category(Category.FULL_BODY).buildExercise();

        ex5 = new Exercise.ExerciseBuilder().name("fifth")
                .executionMetric(ExecutionMetric.withTimer(10, 10))
                .category(Category.FULL_BODY).buildExercise();

        customer = Customer.of("123", "sokol", "guri", LocalDate.of(1998, 07, 10), "grusokww043", "cokle@gmail.com", "0687245", "cokle");

        trainingProgram = new TrainingProgram.TrainingProgramBuilder()
                                        .customer(customer)
                                        .goal(Goal.BUILD_MUSCLE)
                                        .periodValidationFrom(DateUtils.parseDateFromString("2019-04-04"))
                                        .periodValidationTo(DateUtils.parseDateFromString("2019-05-05"))
                                        .buildTrainingProgramPlan();
        trainingProgram.addNewExercise(ex1);
        trainingProgram.addNewExercise(ex2);
        trainingProgram.addNewExercise(ex3);
        trainingProgram.addNewExercise(ex4);
        trainingProgram.addNewExercise(ex5);

    }

    @Test
    public void trainingProgramExercisesTest() {

        assertEquals(trainingProgram.getExercises().size(), 5);

        trainingProgram.removeExercise("fifth");
        assertEquals(trainingProgram.getExercises().size(), 4);

        trainingProgram.addNewExercise(new Exercise.ExerciseBuilder().name("fifth")
                .executionMetric(ExecutionMetric.withRepetitions(10, 10))
                .category(Category.FULL_BODY).buildExercise());
        assertEquals(trainingProgram.getExercises().size(), 5);

    }


    @Test(expected = IllegalStateException.class)
    public void validationPeriodErrorTest() {
        new TrainingProgram.TrainingProgramBuilder()
                .customer(customer)
                .goal(Goal.BUILD_MUSCLE)
                .periodValidationFrom(DateUtils.parseDateFromString("2019-04-04"))
                .periodValidationTo(DateUtils.parseDateFromString("2019-01-05"))
                .buildTrainingProgramPlan();
    }


    @Test(expected = IllegalStateException.class)
    public void addingSameExerciseToProgramTest() {

        Exercise newEx = new Exercise.ExerciseBuilder().name("first")
                .executionMetric(ExecutionMetric.withTimer(10, 10))
                .category(Category.FULL_BODY).buildExercise();

        trainingProgram.addNewExercise(newEx);
    }


}
