package gymman.fitness;

import lombok.Getter;
import lombok.Setter;

/**
 * Type of the execution metric of exercises.
 * It consists in one exercise that can be executed
 * in sets and repetitions.
 *
 */
public class MetricWithRepetitions extends Metric {

    /** repetitions: how many repetitions a set will have. */
    @Getter @Setter private int repetitions;

    /**
     * Constructor to create the Metric with repetitions.
     * Setting the number of sets and the repetitions for
     * each set.
     * @param nrSets : number of sets
     * @param nrRepetitions : number of repetitions
     */
    public MetricWithRepetitions(final int nrSets, final int nrRepetitions) {
        super(nrSets);
        this.setMetricType(MetricType.METRIC_WITH_REPETITIONS);
        this.repetitions = nrRepetitions;
    }

}
