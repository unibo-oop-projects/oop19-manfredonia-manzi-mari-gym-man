package gymman.ui.instructor;

import gymman.common.DuplicateEntityException;
import gymman.fitness.*;
import gymman.ui.navigation.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;


public class CompileTrainingProgramController extends AbstractModifyProgramController{


    public CompileTrainingProgramController(NavigationService nav, TrainingProgramPlanRepository trainingProgramRepo) {
        super(nav, trainingProgramRepo);
    }


    @FXML
    public void saveTrainingProgram() throws DuplicateEntityException {

        if (!areInfoFieldsSelected()) {

        }else {
            if(getAllExercises().size() == 0) {
                Alert alert = new Alert(AlertType.WARNING, "Training Program should have at least one exercise", ButtonType.OK);
                alert.showAndWait();
            }else {
                    Alert alert = new Alert(AlertType.CONFIRMATION,  "Confirm this training program", ButtonType.YES, ButtonType.NO);
                    alert.showAndWait();
                    if(alert.getResult().equals(ButtonType.YES)) {
                        TrainingProgram tp = new TrainingProgram.TrainingProgramBuilder()
                                    .customer(getCustomer())
                                    .goal(getGoal(this.goalCombo.getValue().toString()))
                                    .periodValidationFrom(DateUtils.convertToDateViaInstant(this.fromDateP.getValue()))
                                    .periodValidationTo(DateUtils.convertToDateViaInstant(this.toDateP.getValue()))
                                    .buildTrainingProgramPlan();
                        getAllExercises().forEach((exercise) -> tp.addNewExercise(exercise));
                        getAllExercises().removeAll(getAllExercises());
                    this.trainingProgramRepo.add(tp);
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
