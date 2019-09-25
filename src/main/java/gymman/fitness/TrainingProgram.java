package gymman.fitness;

import java.util.Date;
import java.util.*;
import java.util.concurrent.TimeUnit;

import gymman.common.BaseEntity;
import gymman.customers.Customer;

public class TrainingProgram extends BaseEntity {

    public static class TrainingProgramBuilder {

        private int key;
        private Customer customer;
        private Date validFrom;
        private Date validTo;
        private Goal goal;
        private Set<Exercise> exercises = new HashSet<>();
        /*
         * TODO employee as INSTRUCTOR
         * private Instructor instructor;
         */

        public TrainingProgramBuilder(int key) {
            this.key = key;
        }

        public TrainingProgramBuilder customer(Customer c) {
            this.customer = c;
            return this;
        }

        public TrainingProgramBuilder periodValidationFrom(Date dF) {
            this.validFrom =dF;
            return this;
        }

        public TrainingProgramBuilder periodValidationTo(Date dT) {
            if(getDateDiff(this.validFrom, dT, TimeUnit.DAYS) > MIN_VALIDATION_DAYS) {
                this.validTo = dT;
            }else {
                throw new IllegalStateException("Validation Date not corrct");
            }
            return this;
        }

        public TrainingProgramBuilder goal(Goal g) {
            this.goal = g;
            return this;
        }


        public TrainingProgramBuilder addNewExercise(Exercise e) {
            if(this.exercises.contains(e)) {
                throw new IllegalStateException("Exercise already added");
            }else {
                this.exercises.add(e);
                return this;
            }
        }



        public TrainingProgram buildTrainingProgramPlan() {
            TrainingProgram trainingProgram = new TrainingProgram();

            trainingProgram.customer = this.customer;
            trainingProgram.validFrom = this.validFrom;
            trainingProgram.validTo = this.validTo;
            trainingProgram.goal = this.goal;
            trainingProgram.exercises = this.exercises;


                if(trainingProgram.getCustomer() == null) {
                    throw new IllegalStateException("Training Program not assing to any customer");
                }else {
                    if(trainingProgram.getValidFrom() == null) {
                        throw new IllegalStateException("Validation Date From not specified");
                    }else {
                        if(trainingProgram.getValidTo() == null) {
                            throw new IllegalStateException("Validation Date To not specified");
                        }else {
                             return trainingProgram;
                        }
                    }
                }
            }
        }




    private final static int MIN_VALIDATION_DAYS = 15;

    private int key;
    private Customer customer;
    private Date validFrom;
    private Date validTo;
    private Goal goal;
    private Set<Exercise> exercises = new HashSet<>();

    private TrainingProgram() {

    }

    public int getKey() {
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
            if(getDateDiff(this.getValidFrom(), validTo, TimeUnit.DAYS) > MIN_VALIDATION_DAYS) {
                this.validTo = validTo;
            }else {
                throw new IllegalStateException("Validation To Date not corrct");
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

    /**
     * Get a diff between two dates
     * @param date1 the oldest date
     * @param date2 the newest date
     * @param timeUnit the unit in which you want the diff
     * @return the diff value, in the provided unit
     */
    private static long getDateDiff(Date date1, Date date2, TimeUnit timeUnit) {
        long diffInMillies = date2.getTime() - date1.getTime();
        return timeUnit.convert(diffInMillies, timeUnit);
    }

}
