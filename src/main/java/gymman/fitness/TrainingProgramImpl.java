package gymman.fitness;

import java.util.Date;
import java.util.*;
import java.util.concurrent.TimeUnit;

public class TrainingProgramImpl implements TrainingProgram {

    private final static int MIN_VALIDATION_DAYS = 15;

    private Client client;
    private Date validFrom;
    private Date validTo;
    private Goal goal;
    private int workoutDays;
    private Set<Exercise> exercises = new HashSet<>();

    public TrainingProgramImpl() {
        this.workoutDays = 0;
    }

    @Override
    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }


    @Override
    public Date getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(Date validFrom) {
        this.validFrom = validFrom;
    }

    @Override
    public Date getValidTo() {
        return validTo;
    }

    public void setValidTo(Date validTo) {
        if(getDateDiff(this.getValidFrom(), validTo, TimeUnit.DAYS) > MIN_VALIDATION_DAYS) {
            this.validTo = validTo;
        }else {
            throw new IllegalStateException("Validation Date not corrct");
        }
    }

    @Override
    public Goal getGoal() {
        return goal;
    }

    public void setGoal(Goal goal) {
        this.goal = goal;
    }

    @Override
    public int getWorkoutDays() {
        return workoutDays;
    }

    public void setWorkoutDays(int workoutDays) {
        if(workoutDays < MIN_VALIDATION_DAYS
          || workoutDays > getDateDiff(this.getValidFrom(), this.getValidTo(), TimeUnit.DAYS)) {
            throw new IllegalStateException("Workout days higher than the validation interval");
        }else {
            this.workoutDays = workoutDays;
        }
    }

    @Override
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
