package gymman.ui.instructor;

import java.util.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.*;

import gymman.customers.*;
import gymman.fitness.*;
import gymman.ui.Controller;
import gymman.ui.navigation.*;

/**
 * Class to create the training program interface controller.
 * It will get the data from the instructor interface and will
 * upload them in the view.
 *
 */
public class TrainingProgramController implements Controller{
    /** navigation service */
    private final NavigationService nav;
    /** repository of all the training programs */
    private final TrainingProgramPlanRepository programsRepo;

    /** View Labels **/
    @FXML private Label customerName, contactLabel, cfLabel, typeLabel, durationLabel, goalLabel, validFromLabel, validToLabel, instructorLabel;
    /** training program container **/
    @FXML private AnchorPane programAnchorPane;
    /** exercise container **/
    @FXML private FlowPane exContainer;

    /** alert window */
    private final Alert noProgramAlert  = new Alert(AlertType.WARNING,
                                                           "This customer hasn't any training program. Do you want to compile his Training Program ?!",
                                                            ButtonType.YES, ButtonType.NO);
    /**
     * Constructor to create the TrainingProgram Controller
     * @param nav: the navigation service passed to all controllers
     * @param trainingProgramRepo: the repository of all training programs
     *
     */
    public TrainingProgramController(final NavigationService nav, final TrainingProgramPlanRepository programsRepo) {
        this.nav = nav;
        this.programsRepo = programsRepo;
    }



    @Override
    public void onDisplay() {
        uploadCustomerDataToView();
    }

    /**
     *  Method to pass to the editing interface page.
     */
    @FXML
    public void editTrainingProgram() {
        this.nav.navigate("editTrainingProgram");
    }

    private void uploadCustomerDataToView() {

        final Object customerObj = this.nav.getNavParams().getWithoutRemoving("customer");
        final Object durationObj = this.nav.getNavParams().get("duration");
        final Object typeObj = this.nav.getNavParams().get("type");


        if(Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            if (!hasTrainingProgram(customer.getUsername())) {
                sendDataToController(customer, String.class.cast(typeObj), Integer.class.cast(durationObj));
                askToCompileProgram();
            } else {
                final String type = String.class.cast(typeObj);
                final Integer duration = Integer.class.cast(durationObj);
                final Goal goal = getTrainingProgramPlanOf(customer.getUsername()).get().getGoal();
                final String validFrom = DateUtils.parseDateToString(getTrainingProgramPlanOf(customer.getUsername()).get().getValidFrom());
                final String validTo = DateUtils.parseDateToString(getTrainingProgramPlanOf(customer.getUsername()).get().getValidFrom());

                sendDataToController(customer, String.class.cast(typeObj), Integer.class.cast(durationObj));
                this.customerName.setText(customer.getFirstname()+ " " +customer.getLastname());
                this.contactLabel.setText(customer.getTelephoneNumber());
                this.cfLabel.setText(customer.getFiscalCode());
                this.typeLabel.setText(type);
                this.durationLabel.setText(duration.toString());
                this.goalLabel.setText(goal.toString());
                this.validFromLabel.setText(validFrom);
                this.validToLabel.setText(validTo);
                this.instructorLabel.setText("To be implemented");
            }
            if(this.exContainer.getChildren().size()>0) {
                this.exContainer.getChildren().removeAll(this.exContainer.getChildren());
            }
            getExercisesOf(customer.getUsername()).stream().forEach(exercise -> uploadExercise(exercise));
        }

    }

    private void sendDataToController(final Customer customer, final String type, final int duration) {
            this.nav.getNavParams().set("customer", customer);
            this.nav.getNavParams().set("type", type);
            this.nav.getNavParams().set("duration", duration);

    }

    private void askToCompileProgram() {
        final Optional<ButtonType> result = this.noProgramAlert.showAndWait();
        if (result.get() == ButtonType.YES) {
            compileTrainingProgram();
        } else {
            this.nav.getNavParams().get("customer");
            this.nav.getNavParams().get("type");
            this.nav.getNavParams().get("duration");
            this.nav.back();
        }
    }

    private void compileTrainingProgram() {
        this.nav.navigate("page_compileTrainingProgram");
    }

    private void uploadExercise(final Exercise exercise) {
        final ExerciseController exerciseCtrl = new ExerciseController();
        this.exContainer.getChildren().add(exerciseCtrl.loadExercises(exercise));
    }

    private boolean hasTrainingProgram(final String username) {
        return this.programsRepo.getByUsername(username).isPresent();
    }

    private Optional<TrainingProgram> getTrainingProgramPlanOf(final String username) {
        return this.programsRepo.getByUsername(username);
    }

    private Set<Exercise> getExercisesOf(final String username){
         if(hasTrainingProgram(username)) {
             return this.programsRepo.getByUsername(username).get().getExercises();
        } else {
            return new HashSet<>();
        }
    }

}
