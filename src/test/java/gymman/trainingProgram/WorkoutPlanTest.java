package testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import model.*;

class WorkoutPlanTest {

	
	@Test
	void checkMetricWithTimerExecutionMode() {
		MetricWithTimer timerMetric = ExerciseExecution.withTimer(10);
		
		assertEquals(10, timerMetric.getMinutes());
		timerMetric.setMinutes(55);
		assertEquals(55, timerMetric.getMinutes());
		
		MetricWithSetsAndRepetitions setsAndRep = ExerciseExecution.withSetsAndRepetitions(12, 15);
	}

}
