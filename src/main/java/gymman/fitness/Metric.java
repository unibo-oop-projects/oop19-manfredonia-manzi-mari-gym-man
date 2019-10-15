package gymman.fitness;

import lombok.Getter;
import lombok.Setter;

/**
 * Abstract class of Metric. It is the method of execution of
 * an exercise. It can be in two types :
 *        1- with timer
 *        2- with repetitions
 */
public abstract class Metric {

    /** metric sets. */
    @Getter @Setter private int sets;
    /** metric type. */
    @Getter @Setter private MetricType metricType;

    /**
     * Constructor creating a Metric and
     * setting the number of sets.
     * @param nrSets : number of sets of the metric
     */
    public Metric(final int nrSets) {
        this.sets = nrSets;
    }

    @Override
    public final String toString() {
        return this.metricType.toString();
    }

    /**
     * Enumeration of all Metric Types.
     *
     */
    public enum MetricType {
        METRIC_WITH_TIMER("with timer"),
        METRIC_WITH_REPETITIONS("with repetitions");

        private String type;

        MetricType(final String type) {
            this.type = type;
        }

        @Override
        public final String toString() {
            return this.type;
        }

    }

}
