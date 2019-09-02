package gymman.fitness;

import java.util.*;

import javafx.util.Pair;

/**
 * Exercise interface
 * @author sokol
 *
 */
public interface Exercise {


	String getName();

	Category getCategory();

	Metric getExecutionMetric();

	Set<Pair<Muscle, Integer>> getInvolvedMuscles();

	void addInvolvedMuscle(Muscle m, int percentage);

	void removeInvolvedMuscle(Muscle m);
}
