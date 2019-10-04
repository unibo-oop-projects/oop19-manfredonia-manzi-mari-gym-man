package gymman.fitness;

import lombok.*;
import lombok.Setter;

public abstract class Metric {

    @Getter @Setter protected MetricType metricType;
    @Getter @Setter protected int sets;

    public MetricType getMetric() {
        return this.metricType;
    }


    @Override
    public String toString() {
        return this.metricType.toString();
    }




    public enum MetricType {
        METRIC_WITH_TIMER("with timer"),
        METRIC_WITH_SETS_AND_REPETITIONS("with repetitions");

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
