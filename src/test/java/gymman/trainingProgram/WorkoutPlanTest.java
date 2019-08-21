package gymman.trainingProgram;

import static org.junit.Assert.*;

import org.junit.Test;

import gymman.model.ExerciseExecution;
import gymman.model.MetricWithSetsAndRepetitions;
import gymman.model.MetricWithTimer;

public class WorkoutPlanTest {

	@Test
	public void testMetricWithTimerExecutionMode() {
		MetricWithTimer timerMetric = ExerciseExecution.withTimer(10);

		assertEquals(10, timerMetric.getMinutes());
		timerMetric.setMinutes(55);
		assertEquals(55, timerMetric.getMinutes());

		MetricWithSetsAndRepetitions setsAndRep = ExerciseExecution.withSetsAndRepetitions(12, 15);
	}

}
