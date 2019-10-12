package gymman.fitness;

import lombok.*;

/**
 * Type of the execution metric of exercises.
 * It consists in one exercise that can be executed
 * in sets and repetitions.
 *
 */
public class MetricWithRepetitions extends Metric {

    /** repetitions: how many repetitions a set will have*/
    @Getter @Setter private int repetitions;

    public MetricWithRepetitions(int nrSets, int nrRepetitions) {
        super(nrSets);
        this.metricType = MetricType.METRIC_WITH_REPETITIONS;
        this.repetitions = nrRepetitions;
    }

}
