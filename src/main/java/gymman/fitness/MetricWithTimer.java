package gymman.fitness;

import lombok.*;


/**
 *
 * Type of the execution metric of exercises.
 * It consists in one exercise that can be executed
 * in sets for an amount of time.
 */
public class MetricWithTimer extends Metric{

    @Getter @Setter private int seconds;       /** time of the set execution */

    public MetricWithTimer(int nrSets, int sec) {
        super(nrSets);
        this.metricType = MetricType.METRIC_WITH_TIMER;
        this.seconds = sec;
    }

}
