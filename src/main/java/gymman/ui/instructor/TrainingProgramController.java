package gymman.ui.instructor;

import java.time.LocalDate;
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
                                                           "Questo cliente non ha una scheda d'allenamento.\n"
                                                           +"Vorresti compilare una nuova ?!",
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
        final Object durationObj = this.nav.getNavParams().getWithoutRemoving("duration");
        final Object sinceDateObj = this.nav.getNavParams().getWithoutRemoving("sinceDate");
        final Object typeObj = this.nav.getNavParams().getWithoutRemoving("type");


        if(Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            final String type = String.class.cast(typeObj);
            final LocalDate sinceDate = LocalDate.class.cast(sinceDateObj);
            final Integer duration = Integer.class.cast(durationObj);

            if (!hasTrainingProgram(customer.getUsername())) {
               //sendDataToController(customer, type, duration, sinceDate);
                askToCompileProgram();
            } else {
                final Goal goal = getTrainingProgramPlanOf(customer.getUsername()).get().getGoal();
                final String validFrom = DateUtils.parseDateToString(getTrainingProgramPlanOf(customer.getUsername()).get().getValidFrom());
                final String validTo = DateUtils.parseDateToString(getTrainingProgramPlanOf(customer.getUsername()).get().getValidTo());

               // sendDataToController(customer, type, duration, sinceDate);
                this.customerName.setText(customer.getFirstname()+ " " +customer.getLastname());
                this.contactLabel.setText(customer.getTelephoneNumber());
                this.cfLabel.setText(customer.getFiscalCode());
                this.typeLabel.setText(type);
                this.durationLabel.setText(duration.toString() + " giorni");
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

    /*private void sendDataToController(final Customer customer, final String type, final int duration, final LocalDate sinceDate) {
            this.nav.getNavParams().set("customer", customer);
            this.nav.getNavParams().set("type", type);
            this.nav.getNavParams().set("sinceDate", sinceDate);
            this.nav.getNavParams().set("duration", duration);

    } */

    private void askToCompileProgram() {
        final Optional<ButtonType> result = this.noProgramAlert.showAndWait();
        if (result.get() == ButtonType.YES) {
            compileTrainingProgram();
        } else {
            this.nav.getNavParams().getWithoutRemoving("customer");
            this.nav.getNavParams().getWithoutRemoving("type");
            this.nav.getNavParams().getWithoutRemoving("sinceDate");
            this.nav.getNavParams().getWithoutRemoving("duration");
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
