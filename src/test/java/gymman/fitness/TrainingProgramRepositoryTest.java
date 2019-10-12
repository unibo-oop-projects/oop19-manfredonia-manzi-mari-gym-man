package gymman.fitness;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThat;
import java.time.LocalDate;

import org.junit.Before;
import org.junit.Test;

import gymman.common.DuplicateEntityException;
import gymman.customers.Customer;
import gymman.customers.InvalidValueException;

public class TrainingProgramRepositoryTest {

    TrainingProgramPlanRepository programsRepo = new TrainingProgramPlanRepositoryImpl();
    TrainingProgram manziPlan, ricardoPlan;

    @Before
    public void setUp() throws InvalidValueException, DuplicateEntityException {

        Customer c1 = Customer.builder().firstname("Matteo").lastname("Manzi")
                .username("manzi").fiscalCode("MNZMTT95E22C573O")
                .birthdate(LocalDate.of(1995, 05, 22)).email("ad@gmail.com")
                .telephoneNumber("3317426961").build();

        Customer c2 = Customer.builder().firstname("Ricardo").lastname("Manzi")
                .username("rica").fiscalCode("MNZdeT95E22C573O")
                .birthdate(LocalDate.of(1995, 05, 22)).email("ad@gmail.com")
                .telephoneNumber("3317426961").build();

        Exercise ex1 = new Exercise.ExerciseBuilder().name("first")
                .executionMetric(ExecutionMetric.withTimer(10, 10))
                .category(Category.FULL_BODY).buildExercise();

        Exercise ex2 = new Exercise.ExerciseBuilder().name("second")
                .executionMetric(ExecutionMetric.withTimer(10, 10))
                .category(Category.FULL_BODY).buildExercise();

        Exercise ex3 = new Exercise.ExerciseBuilder().name("third")
                .executionMetric(ExecutionMetric.withTimer(10, 10))
                .category(Category.FULL_BODY).buildExercise();



        manziPlan = new TrainingProgram.TrainingProgramBuilder()
                .customer(c1).goal(Goal.BUILD_MUSCLE)
                .periodValidationFrom(DateUtils.parseDateFromString("2019-04-04"))
                .periodValidationTo(DateUtils.parseDateFromString("2019-05-05"))
                .addNewExercise(ex1).addNewExercise(ex2).buildTrainingProgramPlan();

        ricardoPlan = new TrainingProgram.TrainingProgramBuilder()
                .customer(c2).goal(Goal.BUILD_MUSCLE)
                .periodValidationFrom(DateUtils.parseDateFromString("2019-04-04"))
                .periodValidationTo(DateUtils.parseDateFromString("2019-05-05"))
                .addNewExercise(ex2).addNewExercise(ex3).buildTrainingProgramPlan();

         programsRepo.add(ricardoPlan);
         programsRepo.add(manziPlan);

   }

   @Test
   public void getCustomerInfoTest() {
       TrainingProgram manziDemo = this.programsRepo.getByUsername("manzi").get();
       assertNotNull(manziDemo);

       TrainingProgram ricardoDemo = this.programsRepo.getByUsername("rica").get();
       assertNotNull(ricardoDemo);

       assertThat(manziDemo.getCustomer().getUsername(), is("manzi"));
       assertThat(manziDemo.getCustomer().getFirstname(), is("Matteo"));
       assertThat(manziDemo.getCustomer().getLastname(), is("Manzi"));

       assertThat(ricardoDemo.getCustomer().getUsername(), is("rica"));
       assertThat(ricardoDemo.getCustomer().getFirstname(), is("Ricardo"));
       assertThat(ricardoDemo.getCustomer().getLastname(), is("Manzi"));

   }

   @Test
   public void addAndRemoveExercisesTest() {

       assertEquals(this.manziPlan.getExercises().size(), 2);
       assertEquals(this.programsRepo.getByUsername("manzi").get().getExercises().size(), 2);

       this.manziPlan.removeExercise("first");
       assertEquals(this.manziPlan.getExercises().size(), 1);
       assertEquals(this.programsRepo.getByUsername("manzi").get().getExercises().size(), 1);

       this.ricardoPlan.removeExercise("second");
       assertEquals(this.ricardoPlan.getExercises().size(), 1);
       assertEquals(this.programsRepo.getByUsername("rica").get().getExercises().size(), 1);

       this.manziPlan.removeExercise("third");
       assertEquals(this.manziPlan.getExercises().size(), 1);
       assertEquals(this.programsRepo.getByUsername("manzi").get().getExercises().size(), 1);

       this.ricardoPlan.removeExercise("third");
       assertEquals(this.ricardoPlan.getExercises().size(), 0);
       assertEquals(this.programsRepo.getByUsername("rica").get().getExercises().size(), 0);


       this.manziPlan.addNewExercise(new Exercise.ExerciseBuilder().name("third")
               .executionMetric(ExecutionMetric.withTimer(10, 10))
               .category(Category.FULL_BODY).buildExercise());

       this.ricardoPlan.addNewExercise(new Exercise.ExerciseBuilder().name("third")
                                   .executionMetric(ExecutionMetric.withTimer(10, 10))
                                   .category(Category.FULL_BODY).buildExercise());

       assertEquals(this.manziPlan.getExercises().size(), 2);
       assertEquals(this.programsRepo.getByUsername("manzi").get().getExercises().size(), 2);

       assertEquals(this.ricardoPlan.getExercises().size(), 1);
       assertEquals(this.programsRepo.getByUsername("rica").get().getExercises().size(), 1);

   }


   @Test
   public void modifyTrainingProgramInfoTest() {
      assertEquals(this.manziPlan.getGoal(), Goal.BUILD_MUSCLE);
      assertEquals(this.programsRepo.getByUsername("manzi").get().getGoal(), Goal.BUILD_MUSCLE);

      this.manziPlan.setGoal(Goal.DEFENITION);
      assertEquals(this.manziPlan.getGoal(), Goal.DEFENITION);
      assertEquals(this.programsRepo.getByUsername("manzi").get().getGoal(), Goal.DEFENITION);

      assertEquals(this.ricardoPlan.getGoal(), Goal.BUILD_MUSCLE);
      assertEquals(this.programsRepo.getByUsername("rica").get().getGoal(), Goal.BUILD_MUSCLE);

      this.ricardoPlan.setGoal(Goal.INCREASE_MUSCLE_SIZE);
      assertEquals(this.ricardoPlan.getGoal(), Goal.INCREASE_MUSCLE_SIZE);
      assertEquals(this.programsRepo.getByUsername("rica").get().getGoal(), Goal.INCREASE_MUSCLE_SIZE);

   }

   @Test(expected = DuplicateEntityException.class)
   public void addTwoProgramsForSameCustomerTest() throws InvalidValueException, DuplicateEntityException{
       Customer c1 = Customer.builder().firstname("Matteo").lastname("Manzi")
               .username("manzi").fiscalCode("MNZMTT95E22C573O")
               .birthdate(LocalDate.of(1995, 05, 22)).email("ad@gmail.com")
               .telephoneNumber("3317426961").build();

      this.programsRepo.add(new TrainingProgram.TrainingProgramBuilder()
               .customer(c1).goal(Goal.BUILD_MUSCLE)
               .periodValidationFrom(DateUtils.parseDateFromString("2019-04-04"))
               .periodValidationTo(DateUtils.parseDateFromString("2019-05-05"))
               .buildTrainingProgramPlan());

   }

   @Test
   public void removeAndAddTrainingProgramTest() throws DuplicateEntityException {
       assertEquals(this.programsRepo.getAll().size(), 2);

       this.programsRepo.remove(manziPlan);
       assertEquals(this.programsRepo.getAll().size(), 1);

       this.programsRepo.add(manziPlan);
       assertEquals(this.programsRepo.getAll().size(), 2);

   }


   @Test(expected = IllegalStateException.class)
   public void addingSameExerciseTest() {
       this.manziPlan.addNewExercise(new Exercise.ExerciseBuilder().name("first")
               .executionMetric(ExecutionMetric.withTimer(10, 10))
               .category(Category.FULL_BODY).buildExercise());
   }


}
