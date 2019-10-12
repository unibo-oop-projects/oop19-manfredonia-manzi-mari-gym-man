package gymman.ui.instructor;

import gymman.common.DuplicateEntityException;
import gymman.fitness.*;
import gymman.ui.navigation.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;

/**
 * Class used to create a new {@link TrainingProgram}. The new training
 * program should contain at least one exercise.
 *
 */
public class CompileTrainingProgramController extends AbstractModifyProgramController{

    /**
     * Constructor of {@link CompileTrainingProgramController}.
     * @param nav: the navigation service, used to controllers communication
     * @param tProgramRepo: all training programs repository
     */
    public CompileTrainingProgramController(final NavigationService nav, final TrainingProgramPlanRepository tProgramRepo) {
        super(nav, tProgramRepo);
    }

    /**
     * Method to save to the {@link TrainingProgramPlanRepository} the new
     * {@link TrainingProgram}. The training program will not be saved if
     * there isn't at least one {@link Exercise}. After saving the new program,
     * it will turn back to the instructor interface.
     *
     * @throws DuplicateEntityException: if the training program already exist
     */
    @FXML
    public void saveTrainingProgram() throws DuplicateEntityException {

        /*
         * Control if all the necessary information have been filled.
         * If not don't save the training program, otherwise continue the
         * to steps to save it.
         */
        if (!areInfoFieldsSelected()) {

        }else {
            /*
             * Necessary information have been filled. Control if there is at least
             * one exercise.
             */
            if(getAllExercises().size() == 0) {
                final Alert alert = new Alert(AlertType.WARNING, "Training Program should have at least one exercise", ButtonType.OK);
                alert.showAndWait();
            }else {
                    final Alert alert = new Alert(AlertType.CONFIRMATION,  "Confirm this training program", ButtonType.YES, ButtonType.NO);
                    alert.showAndWait();
                    if(alert.getResult().equals(ButtonType.YES)) {
                        final TrainingProgram trainingPrg = new TrainingProgram.TrainingProgramBuilder()
                                    .customer(getCustomer())
                                    .goal(getGoal(this.goalCombo.getValue().toString()))
                                    .periodValidationFrom(DateUtils.convertToDateViaInstant(this.fromDateP.getValue()))
                                    .periodValidationTo(DateUtils.convertToDateViaInstant(this.toDateP.getValue()))
                                    .buildTrainingProgramPlan();
                        getAllExercises().forEach((exercise) -> trainingPrg.addNewExercise(exercise));
                        getAllExercises().removeAll(getAllExercises());
                    this.trainingProgramRepo.add(trainingPrg);
                   }else if(alert.getResult().equals(ButtonType.NO)) {
                       resetExerciseFields();
                       this.nav.navigate("instructor");
                   }
            }
        }

        resetExerciseFields();
        this.nav.navigate("instructor");
    }

}
