package gymman.fitness;

import lombok.*;
import lombok.Setter;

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
        METRIC_WITH_TIMER("with timer"), METRIC_WITH_REPETITIONS("with repetitions");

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
