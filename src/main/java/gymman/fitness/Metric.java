package gymman.fitness;

import lombok.*;

/**
 * Abstract class of Metric. It is the method of execution of
 * an exercise. It can be in two types :
 *        1- with timer
 *        2- with repetitions
 */
public abstract class Metric {

    @Getter @Setter private int sets;
    @Getter  protected MetricType metricType;


    public Metric(int nrSets) {
        this.sets = nrSets;
    }

    @Override
    public String toString() {
        return this.metricType.toString();
    }

    public enum MetricType {
        METRIC_WITH_TIMER("with timer"),
        METRIC_WITH_REPETITIONS("with repetitions");

        private String type;

        MetricType(final String type) {
            this.type = type;
        }

        @Override
        public String toString() {
            return this.type;
        }

    }

}
