package gymman.fitness;

import static org.junit.Assert.*;
import org.junit.*;

import gymman.fitness.Metric.MetricType;

public class ExecutionMetricTest {

    private final Metric timerMetric = ExecutionMetric.withTimer(10, 10);
    private final Metric repetitionMetric = ExecutionMetric.withRepetitions(10, 10);


	@Test
	public void timerMetricTest() {

	    assertEquals(timerMetric.getMetricType(), MetricType.METRIC_WITH_TIMER);
        assertNotEquals(timerMetric.getMetricType(), MetricType.METRIC_WITH_REPETITIONS);

        assertEquals(timerMetric.getSets(), 10);
        assertNotEquals(timerMetric.getSets(), 11);

        timerMetric.setSets(15);
        assertNotEquals(timerMetric.getSets(), 10);
        assertEquals(timerMetric.getSets(), 15);


        assertEquals(((MetricWithTimer) timerMetric).getSeconds(), 10);
        assertNotEquals(((MetricWithTimer) timerMetric).getSeconds(), 11);


        ((MetricWithTimer) timerMetric).setSeconds(11);
        assertNotEquals(((MetricWithTimer) timerMetric).getSeconds(), 10);
        assertEquals(((MetricWithTimer) timerMetric).getSeconds(), 11);


	}

	@Test
	public void repetitionsMetricTest() {

        assertEquals(repetitionMetric.getMetricType(), MetricType.METRIC_WITH_REPETITIONS);
        assertNotEquals(repetitionMetric.getMetricType(), MetricType.METRIC_WITH_TIMER);

        assertEquals(repetitionMetric.getSets(), 10);
        assertNotEquals(repetitionMetric.getSets(), 11);

        repetitionMetric.setSets(15);
        assertNotEquals(repetitionMetric.getSets(), 10);
        assertEquals(repetitionMetric.getSets(), 15);


        assertEquals(((MetricWithRepetitions) repetitionMetric).getRepetitions(), 10);
        assertNotEquals(((MetricWithRepetitions) repetitionMetric).getRepetitions(), 11);


        ((MetricWithRepetitions) repetitionMetric).setRepetitions(11);
        assertNotEquals(((MetricWithRepetitions) repetitionMetric).getRepetitions(), 10);
        assertEquals(((MetricWithRepetitions) repetitionMetric).getRepetitions(), 11);
	}


    @Test(expected = IllegalArgumentException.class)
    public void illegalTimerMetricParametersTest() {
        Metric timerMetric = ExecutionMetric.withTimer(0, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void illegalRepetitionsMetricParametersTest() {
        Metric timerMetric = ExecutionMetric.withRepetitions(0, 0);
    }
}
