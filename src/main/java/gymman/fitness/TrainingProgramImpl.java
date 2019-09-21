package gymman.fitness;

import java.util.Date;
import java.util.*;
import java.util.concurrent.TimeUnit;

import gymman.common.BaseEntity;
import gymman.customers.Customer;

public class TrainingProgramImpl extends BaseEntity implements TrainingProgram {

    private final static int MIN_VALIDATION_DAYS = 15;

    private int key;
    private Customer customer;
    private Date validFrom;
    private Date validTo;
    private Goal goal;
    private Set<Exercise> exercises = new HashSet<>();

    private TrainingProgramImpl() {
        this.key = 0;
    }

    @Override
    public int getKey() {
        return this.key;
    }

    public void setKey(int key) {
        this.key = key;
    }


    @Override
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer client) {
        this.customer = client;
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
