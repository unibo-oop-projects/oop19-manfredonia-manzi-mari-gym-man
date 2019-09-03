package gymman.fitness;

import java.util.*;

public class TrainingProgramBuilder implements Training {

    private TrainingProgramImpl trainingProgram = new TrainingProgramImpl();

    @Override
    public TrainingProgramBuilder assign(Client c) {
        this.trainingProgram.setClient(c);
        return this;
    }

    @Override
    public TrainingProgramBuilder periodValidationFrom(Date dF) {
        this.trainingProgram.setValidFrom(dF);
        return this;
    }

    @Override
    public TrainingProgramBuilder periodValidationTo(Date dT) {
        this.trainingProgram.setValidTo(dT);
        return this;
    }

    @Override
    public TrainingProgramBuilder goal(Goal g) {
        this.trainingProgram.setGoal(g);
        return this;
    }

    @Override
    public TrainingProgramBuilder workoutDays(int nrDays) {
        this.trainingProgram.setWorkoutDays(nrDays);
        return this;
    }

    @Override
    public void addNewExercise(SimpleExercise e) {
        if(this.trainingProgram.getExercises().contains(e)) {
            throw new IllegalStateException("Exercise already added");
        }else {
            this.trainingProgram.getExercises().add(e);
        }
    }

    @Override
    public Training trainingProgramPlan() {
        if(this.trainingProgram.getClient() == null) {
            throw new IllegalStateException("Training Program not assing to any client");
        }else {
            if(this.trainingProgram.getValidFrom() == null) {
                throw new IllegalStateException("Validation Date From not specified");
            }else {
                if(this.trainingProgram.getValidTo() == null) {
                    throw new IllegalStateException("Validation Date To not specified");
                }else {
                    if(this.trainingProgram.getWorkoutDays() == 0) {
                        throw new IllegalStateException("Workout days not specified");
                    }
                    if(this.trainingProgram.getExercises().isEmpty()) {
                        throw new IllegalStateException("Exercise already added");
                    }else {
                        return this;
                    }
                }
            }
        }
    }

}
