package gymman.fitness;

import java.util.*;
import gymman.common.BaseEntity;
import gymman.customers.Customer;
import lombok.Getter;
import lombok.Setter;

/**
 * Class to create a new TrainingProgram extending {@link BaseEntity} class.
 * Offering the possibility to add and remove exercises from the training program.
 *
 */
public class TrainingProgram extends BaseEntity implements EditableTrainingProgram {
    /** Minimum validation days to consider a program as valid */
    private final static int MIN_VALID_DAYS = 1;
    /** Key of training program is equal as customer's user name **/
    @Getter @Setter private String key;
    /** Training program headed to this customer **/
    @Getter @Setter private Customer customer;
    /** Program start date **/
    @Getter @Setter private Date validFrom;
    /** Program expire date **/
    @Getter @Setter private Date validTo;
    /** Goal of training programs **/
    @Getter @Setter private Goal goal;
    /** Set of all the exercises of training program. Firstly is empty **/
    @Getter @Setter private Set<Exercise> exercises;

    /**
     * Class to implement the {@link ProgramBuilder} interface.
     * Check if all the informations to create a new {@link TrainingProgram}
     * have been full-filled.
     *
     */
    public static class TrainingProgramBuilder implements ProgramBuilder {
        /** Key of training program is equal as customer's user name **/
        private String key;
        /** Training program headed to this customer **/
        private Customer customer;
        /** Program start date **/
        private Date validFrom;
        /** Program expire date **/
        private Date validTo;
        /** Goal of training programs **/
        private Goal programGoal;
        /** Set of all the exercises of training program. Firstly is empty **/
        private final Set<Exercise> exercises = new HashSet<>();
        /*
         * TODO employee as INSTRUCTOR private Instructor instructor;
         */


        @Override
        public TrainingProgramBuilder customer(final Customer customer) {
            this.customer = customer;
            this.key = customer.getUsername();
            return this;
        }

        @Override
        public TrainingProgramBuilder periodValidationFrom(final Date dateFrom) {
            this.validFrom = dateFrom;
            return this;
        }

        @Override
        public TrainingProgramBuilder periodValidationTo(final Date dateTo) {
            if (DateUtils.daysBetweenDates(this.validFrom, dateTo
                    ) < MIN_VALID_DAYS) {
                throw new IllegalStateException("Validation Date not correct");
            } else {
                this.validTo = dateTo;
            }
            return this;
        }

        @Override
        public TrainingProgramBuilder goal(final Goal exGoal) {
            this.programGoal = exGoal;
            return this;
        }

        @Override
        public TrainingProgramBuilder addNewExercise(final Exercise newExercise) {
            if (this.exercises.contains(newExercise)) {
                throw new IllegalStateException("Exercise already added");
            } else {
                this.exercises.add(newExercise);
                return this;
            }
        }

        @Override
        public TrainingProgram buildTrainingProgramPlan() {
            final TrainingProgram trainingProgram = new TrainingProgram();

            trainingProgram.key = this.key;
            trainingProgram.customer = this.customer;
            trainingProgram.validFrom = this.validFrom;
            trainingProgram.validTo = this.validTo;
            trainingProgram.goal = this.programGoal;
            trainingProgram.exercises =this.exercises;

            if (trainingProgram.getCustomer() == null) {
                throw new IllegalStateException("Training Program not assing to any customer");
            } else {
                if (trainingProgram.getValidFrom() == null) {
                    throw new IllegalStateException("Validation Date From not specified");
                } else {
                    if (trainingProgram.getValidTo() == null) {
                        throw new IllegalStateException("Validation Date To not specified");
                    } else {
                        return trainingProgram;
                    }
                }
            }
        }

    }


    private TrainingProgram() {
        super();
        exercises = new HashSet<>();

    }

    /**
     * Method to set the validation expire date  of the {@link TrainingProgram}.
     *
     * @param {@link Date} validTo: expire date
     * @throws IllegalStateException validation period is not correct.
     *
     */
    public void setValidTo(final Date validTo) {
        if(this.validFrom == null) {
            throw new IllegalStateException("Validation From Date not corrct");
        }
        else {
            if(DateUtils.daysBetweenDates(this.getValidFrom(), validTo) < MIN_VALID_DAYS) {
                throw new IllegalStateException("Validation To Date not corrct");
            }else {
                this.validTo = validTo;
            }
        }
    }


    @Override
    public void addNewExercise(final Exercise newExercise) {
        if (containsExercise(newExercise.getName())) {
            throw new IllegalStateException("Exercise already added");
        } else {
            this.exercises.add(newExercise);
        }
    }


    @Override
    public void removeExercise(final String name) {
        this.exercises.removeIf((ex) -> ex.getName().equals(name));
    }

    private List<String> getExercisesNames(){
        final List<String> exNames  = new ArrayList<>();
        this.exercises.forEach((ex)-> exNames.add(ex.getName()));
        return exNames;
    }

    private boolean containsExercise(final String name) {
        return this.getExercisesNames().stream().filter((ex)-> ex.equals(name)).findAny().isPresent();
    }

}
