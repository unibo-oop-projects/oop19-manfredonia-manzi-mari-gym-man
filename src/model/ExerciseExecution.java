package model;

public class ExerciseExecution {
	
//	private final static String METRIC_WITH_TIMER = "metric_with_timer";
//	private final static String METRIC_WITH_SETS_AND_REPETITIONS = "metric_with_sets_and_repetitions";

		
	public static Metric withTimer(int minutes) {
		return new MetricWithTimer(minutes);
	}
	
	public static Metric withSetsAndRepetitions(int nrSets, int nrRepetitions) {
		return new MetricWithSetsAndRepetitions(nrSets, nrRepetitions);
	}
	
}
