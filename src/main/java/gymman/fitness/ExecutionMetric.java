package gymman.fitness;

public final class ExecutionMetric {

    private final static double MAX_SECONDS_ALLOWED = 300;
    private final static double MIN_SECONDS_ALLOWED = 5;
    private final static int MIN_SETS = 1;
    private final static int MAX_SETS = 50;
    private final static int MAX_REPETITIONS = 15;
    private final static int MIN_REPETITIONS = 0;

    public static Metric withTimer(int sets, int seconds) {
        if (seconds < MIN_SECONDS_ALLOWED || seconds > MAX_SECONDS_ALLOWED) {
            throw new IllegalArgumentException("Illegal minute value");
        } else {
            return new MetricWithTimer(sets, seconds);
        }
    }

    public static Metric withRepetitions(int sets, int nrRepetitions) {

        if (sets < MIN_SETS || sets > MAX_SETS || nrRepetitions < MIN_REPETITIONS || nrRepetitions > MAX_REPETITIONS) {
            throw new IllegalArgumentException("Illegal sets or repetitions value");
        } else {
            return new MetricWithRepetitions(sets, nrRepetitions);
        }
    }

}
