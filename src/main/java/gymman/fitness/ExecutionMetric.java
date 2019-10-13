package gymman.fitness;

/**
 * A factory class to create the exercise execution metric.
 * This metric can be :
 *      1- with timer
 *      2- with repetitions
 */
public final class ExecutionMetric {

    /** maximum seconds allowed for a set. **/
    private static final double MAX_SEC_ALLOWED = 300;
    /** minimum seconds allowed for a set. **/
    private static final double MIN_SEC_ALLOWED = 5;
    /** minimum sets for an exercise. **/
    private static final int MIN_SETS = 1;
    /** maximum sets for an exercise. **/
    private static final int MAX_SETS = 50;
    /** maximum repetitions allowed for an exercise. **/
    private static final int MAX_REPETITIONS = 15;
    /** minimum repetitions allowed for an exercise. **/
    private static final int MIN_REPETITIONS = 0;

    private ExecutionMetric() {
    }

    /**
     * Method to create the {@link MetricWithTimer}.
     *
     * @param sets : the number of sets of this exercise
     * @param seconds : for how many seconds this set with be executed
     * @return a {@link Metric} with timer
     * @throws {@link IllegalStateException} if the parameters are not correct
     */
    public static Metric withTimer(final int sets, final int seconds) {
        if (seconds < MIN_SEC_ALLOWED || seconds > MAX_SEC_ALLOWED) {
            throw new IllegalArgumentException("Illegal minute value");
        } else {
            return new MetricWithTimer(sets, seconds);
        }
    }


    /**
     * Method to create the {@link MetricWithRepetitions}.
     *
     * @param sets : the number of sets of this exercise
     * @param nrRepetitions : for how many times this set with be executed
     * @return a {@link Metric} with repetitions
     * @throws {@link IllegalStateException} if the parameters are not correct
     */
    public static Metric withRepetitions(final int sets, final int nrRepetitions) {

        if (sets < MIN_SETS || sets > MAX_SETS || nrRepetitions < MIN_REPETITIONS || nrRepetitions > MAX_REPETITIONS) {
            throw new IllegalArgumentException("Illegal sets or repetitions value");
        } else {
            return new MetricWithRepetitions(sets, nrRepetitions);
        }
    }

}
