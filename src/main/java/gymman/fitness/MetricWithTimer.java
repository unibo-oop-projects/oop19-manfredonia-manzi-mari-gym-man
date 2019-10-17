package gymman.fitness;

import lombok.Getter;
import lombok.Setter;

/**
 *
 * Type of the execution metric of exercises.
 * It consists in one exercise that can be executed
 * in sets for an amount of time.
 */
public class MetricWithTimer extends Metric {

    /** time of the set execution. */
    @Getter @Setter private int seconds;

    /**
     * Constructor to create the Metric with timer.
     * Setting the number of sets and the timer for
     * each set.
     * @param nrSets : number of sets
     * @param sec : timer of each set
     */
    public MetricWithTimer(final int nrSets, final int sec) {
        super(nrSets);
        this.setMetricType(MetricType.METRIC_WITH_TIMER);
        this.seconds = sec;
    }

}
