package gymman.fitness;

import lombok.*;

public class MetricWithTimer extends Metric{

    @Getter @Setter private int seconds;

    public MetricWithTimer(int nrSets, int sec) {
        super(nrSets);
        this.metricType = MetricType.METRIC_WITH_TIMER;
        this.seconds = sec;
    }

}
