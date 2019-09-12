package gymman.fitness;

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


    private final String actualName;

    private Muscle(final String actualName){
        this.actualName = actualName;
    }

    @Override
    public String toString(){
        return this.actualName;
    }


    /*
    public List<Muscle> getAllMuscles(){
        List<Muscle> musclesList = new ArrayList<>();

        for (final Muscle m: Muscle.values()){
             musclesList.add(m);
        }

        return musclesList;
    }
    */
 }

