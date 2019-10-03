package gymman.fitness;

import lombok.*;

public class MetricWithTimer extends Metric {

    @Getter @Setter private double minutes;

    public MetricWithTimer(int sets, double min) {
        this.sets = sets;
        this.metricType = MetricType.METRIC_WITH_TIMER;
        this.minutes = min;
    }

}
