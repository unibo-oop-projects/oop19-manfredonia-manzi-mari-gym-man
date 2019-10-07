package gymman.fitness;

import lombok.*;

public class MetricWithRepetitions extends Metric {


    @Getter @Setter private int repetitions;

    public MetricWithRepetitions(int nrSets, int nrRepetitions) {
        super(nrSets);
        this.metricType = MetricType.METRIC_WITH_REPETITIONS;
        this.repetitions = nrRepetitions;
    }

}
