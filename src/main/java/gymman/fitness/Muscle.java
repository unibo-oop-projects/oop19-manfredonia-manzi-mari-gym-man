package gymman.fitness;

/**
 * Enumeration with the list of the involved muscles.
 */
public enum Muscle {

    ABDUCTORS("abductors"),
    ABDOMINALS("abdominals"),
    ADDUCTORS("adductors"),
    FOREARMS("forearms"),
    BICEPS("biceps"),
    DORSALS("dorsals"),
    GLUTEUS("gluteus"),
    PECTORALS("pectorals"),
    CALVES("calves"),
    QUADRICEPS("quadriceps"),
    SHOULDERS("shoulders"),
    TRAPEZIUS("trapezius"),
    TRICEPS("triceps"),
    FEMORALS("femorals");

    /** muscle name denomination **/
    private final String actualName;

    Muscle(final String actualName) {
        this.actualName = actualName;
    }

    @Override
    public String toString() {
        return this.actualName;
    }
}
