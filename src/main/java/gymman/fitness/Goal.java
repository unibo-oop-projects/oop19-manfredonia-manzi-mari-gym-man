package gymman.fitness;

public enum Goal {


    GAIN_STRENGTH("gain_strength"),
    INCREASE_MUSCLE_SIZE("increase_muscle_size"),
    DEFENITION("defenition"),
    SLIMMING("slimming"),
    BUILD_MUSCLE("build_muscle");

    private final String goal;

    private Goal(final String g) {
        this.goal = g;
    }

    @Override
    public String toString(){
        return this.goal;
    }

}
