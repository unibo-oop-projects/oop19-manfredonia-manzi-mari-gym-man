package gymman.fitness;

import static org.junit.Assert.*;

import org.junit.Test;

public class ExerciseExecutionTest {

	@Test
	public void metricWithSetsAndRepetitionsTest() {
	    MetricWithSetsAndRepetitions metricSR = ExecutionMetric.withSetsAndRepetitions(10, 10);
	    assertTrue(metricSR.getSets() == 10);
        assertTrue(metricSR.getRepetitions() == 10);

	    metricSR.setSets(11);
	    metricSR.setRepetitions(11);
        assertTrue(metricSR.getSets() == 11);
        assertFalse(metricSR.getSets() == 10);
        assertTrue(metricSR.getRepetitions() == 11);
        assertFalse(metricSR.getRepetitions() == 10);
	}

	@Test
	public void metricWithTimer() {
	    MetricWithTimer metricT = ExecutionMetric.withTimer(1.5);
	    assertEquals(metricT.getMinutes(), 1.5, 0);
	}
}
