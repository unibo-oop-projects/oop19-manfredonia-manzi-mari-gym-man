package gymman.fitness;

import java.util.*;
import javafx.util.*; // Import Pair class

public class SimpleExercise implements Exercise {


	private String name;
	private Category category;
	private Metric executionMode;
	private Set<Pair<Muscle, Integer>> involvedMuscles = new HashSet<>();


	public SimpleExercise(String nameE, Category categoryE, Metric executionMetric) {
		this.name = nameE;
		this.category = categoryE;
		this.executionMode = executionMetric;
	}

	public SimpleExercise() {

	}


	@Override
    public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	@Override
    public Category getCategory() {
		return category;
	}

	public void setCategory(Category categoryE) {
		this.category = categoryE;
	}

    @Override
	public Metric getExecutionMetric() {
		return executionMode;
	}

	public void setExecutionMetric(Metric executionMetric) {
		this.executionMode = executionMetric;
	}


    @Override
    public void addInvolvedMuscle(Muscle m, int percentage) {
        if(this.isMuscleInvolved(m)) {
            throw new IllegalStateException("Muscle already involved");
        }
        this.involvedMuscles.add(new Pair<>(m, percentage));

    }

    @Override
    public void removeInvolvedMuscle(Muscle m) {
        if(this.isMuscleInvolved(m)) {
            this.involvedMuscles.removeIf(muscle -> this.isMuscleInvolved(m));
        }else {
            throw new IllegalStateException("Muscle not involved");
        }

    }

    @Override
    public Set<Pair<Muscle, Integer>> getInvolvedMuscles() {
        return this.involvedMuscles;
    }

    private boolean isMuscleInvolved(Muscle muscle) {
        Iterator<Pair<Muscle, Integer>> it = this.involvedMuscles.iterator();
         while(it.hasNext()) {
             if(it.next().getKey().equals(muscle)) {
                 return true;
             }
         }
         return false;
    }
}
