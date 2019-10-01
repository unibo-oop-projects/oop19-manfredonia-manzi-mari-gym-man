package gymman.fitness;

public abstract class Metric {

    protected MetricType metricType;

    public MetricType getMetric() {
        return this.metricType;
    }

    public enum MetricType {
        METRIC_WITH_TIMER("with timer"),
        METRIC_WITH_SETS_AND_REPETITIONS("with sets and repetitions");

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
