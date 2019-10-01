package gymman.fitness;

public class MetricWithTimer extends Metric {

    private double minutes;

    public MetricWithTimer(double min) {
        this.metricType = MetricType.METRIC_WITH_TIMER;
        this.minutes = min;
    }

    public double getMinutes() {
        return minutes;
    }

    public void setMinutes(double minutes) {
        this.minutes = minutes;
    }

}
