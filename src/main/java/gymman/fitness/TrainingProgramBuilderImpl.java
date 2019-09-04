package gymman.fitness;

import java.util.*;

import gymman.customers.Customer;

public class TrainingProgramBuilderImpl implements TrainingProgramBuilder {

    private TrainingProgramImpl trainingProgram = new TrainingProgramImpl();


    @Override
    public TrainingProgramBuilderImpl key(int i) {
        this.trainingProgram.setKey(i);
        return this;    }


    @Override
    public TrainingProgramBuilderImpl customer(Customer c) {
        this.trainingProgram.setCustomer(c);
        return this;
    }

    @Override
    public TrainingProgramBuilderImpl periodValidationFrom(Date dF) {
        this.trainingProgram.setValidFrom(dF);
        return this;
    }

    @Override
    public TrainingProgramBuilderImpl periodValidationTo(Date dT) {
        this.trainingProgram.setValidTo(dT);
        return this;
    }

    @Override
    public TrainingProgramBuilderImpl goal(Goal g) {
        this.trainingProgram.setGoal(g);
        return this;
    }

    @Override
    public TrainingProgramBuilderImpl addNewExercise(Exercise e) {
        if(this.trainingProgram.getExercises().contains(e)) {
            throw new IllegalStateException("Exercise already added");
        }else {
            this.trainingProgram.getExercises().add(e);
            return this;
        }
    }


    @Override
    public TrainingProgram trainingProgramPlan() {
        if(this.trainingProgram.getKey() == 0) {
            throw new IllegalStateException("Training Program missing ID Key");
        }else {
            if(this.trainingProgram.getCustomer() == null) {
                throw new IllegalStateException("Training Program not assing to any customer");
            }else {
                if(this.trainingProgram.getValidFrom() == null) {
                    throw new IllegalStateException("Validation Date From not specified");
                }else {
                    if(this.trainingProgram.getValidTo() == null) {
                        throw new IllegalStateException("Validation Date To not specified");
                    }else {
                        if(this.trainingProgram.getExercises().isEmpty()) {
                            throw new IllegalStateException("No exercises to this Training Program");
                        }else {
                            return this.trainingProgram;
                        }
                    }
                }
            }
        }
    }

}
