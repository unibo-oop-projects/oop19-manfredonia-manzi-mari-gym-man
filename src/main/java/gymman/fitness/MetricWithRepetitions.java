package gymman.fitness;

public class MetricWithRepetitions extends Metric {

    private int repetitions;

    public MetricWithRepetitions(int nrSets, int nrRepetitions) {
        this.metricType = MetricType.METRIC_WITH_SETS_AND_REPETITIONS;
        this.sets = nrSets;
        this.repetitions = nrRepetitions;
    }

    @Override
    public int getSets() {
        return sets;
    }

    @Override
    public void setSets(int sets) {
        this.sets = sets;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

}
