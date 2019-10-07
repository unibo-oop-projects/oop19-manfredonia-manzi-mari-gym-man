package gymman.fitness;

import java.util.Date;
import java.util.*;
import java.util.concurrent.TimeUnit;

import gymman.common.BaseEntity;
import gymman.customers.Customer;

public class TrainingProgram extends BaseEntity {

    public static class TrainingProgramBuilder {

        private String key;
        private Customer customer;
        private Date validFrom;
        private Date validTo;
        private Goal goal;
        private Set<Exercise> exercises = new HashSet<>();
        /*
         * TODO employee as INSTRUCTOR private Instructor instructor;
         */

        public TrainingProgramBuilder() {

        }

        public TrainingProgramBuilder customer(Customer c) {
            this.customer = c;
            this.key = c.getUsername();
            return this;
        }

        public TrainingProgramBuilder periodValidationFrom(Date dateFrom) {
            this.validFrom = dateFrom;
            return this;
        }

        public TrainingProgramBuilder periodValidationTo(Date dateTo) {
            if (DateUtils.getDateDiff(this.validFrom, dateTo, TimeUnit.DAYS) < MIN_VALIDATION_DAYS) {
                throw new IllegalStateException("Validation Date not correct");
            } else {
                this.validTo = dateTo;
            }
            return this;
        }

        public TrainingProgramBuilder goal(Goal g) {
            this.goal = g;
            return this;
        }

        public TrainingProgramBuilder addNewExercise(Exercise e) {
            if (this.exercises.contains(e)) {
                throw new IllegalStateException("Exercise already added");
            } else {
                this.exercises.add(e);
                return this;
            }
        }

        public TrainingProgram buildTrainingProgramPlan() {
            TrainingProgram trainingProgram = new TrainingProgram();

            trainingProgram.key = this.key;
            trainingProgram.customer = this.customer;
            trainingProgram.validFrom = this.validFrom;
            trainingProgram.validTo = this.validTo;
            trainingProgram.goal = this.goal;
            trainingProgram.exercises =this.exercises;

            if (trainingProgram.getCustomer() == null) {
                throw new IllegalStateException("Training Program not assing to any customer");
            } else {
                if (trainingProgram.getValidFrom() == null) {
                    throw new IllegalStateException("Validation Date From not specified");
                } else {
                    if (trainingProgram.getValidTo() == null) {
                        throw new IllegalStateException("Validation Date To not specified");
                    } else {
                        return trainingProgram;
                    }
                }
            }
        }

    }

    private final static int MIN_VALIDATION_DAYS = 1;

    private String key;
    private Customer customer;
    private Date validFrom;
    private Date validTo;
    private Goal goal;
    private Set<Exercise> exercises;

    private TrainingProgram() {
        exercises = new HashSet<>();

    }

    public String getKey() {
        return this.key;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer client) {
        this.customer = client;
    }

    public Date getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(Date validFrom) {
        this.validFrom = validFrom;
    }

    public Date getValidTo() {
        return validTo;
    }

    public void setValidTo(Date validTo) {
        if(this.validFrom == null) {
            throw new IllegalStateException("Validation From Date not corrct");
        }
        else {
            if(DateUtils.getDateDiff(this.getValidFrom(), validTo, TimeUnit.DAYS) < MIN_VALIDATION_DAYS) {
                throw new IllegalStateException("Validation To Date not corrct");
            }else {
                this.validTo = validTo;
            }
        }
    }

    public Goal getGoal() {
        return goal;
    }

    public void setGoal(Goal goal) {
        this.goal = goal;
    }

    public Set<Exercise> getExercises() {
        return this.exercises;
    }

    public void addNewExercise(Exercise e) {
        if (containsExercise(e.getName())) {
            throw new IllegalStateException("Exercise already added");
        } else {
            this.exercises.add(e);
        }
    }

    private List<String> getExercisesNames(){
        List<String> exNames  = new ArrayList<>();
        this.exercises.forEach((ex)-> exNames.add(ex.getName()));
        System.out.println(exNames);
        return exNames;
    }

    private boolean containsExercise(String name) {
        return this.getExercisesNames().stream().filter((ex)-> ex.equals(name)).findAny().isPresent();
    }

    public void removeExercise(String name) {
        this.exercises.removeIf((ex) -> ex.getName().equals(name));
    }

}
