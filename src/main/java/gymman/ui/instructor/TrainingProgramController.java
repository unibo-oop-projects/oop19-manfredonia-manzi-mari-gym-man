package gymman.ui.instructor;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import gymman.customers.Customer;
import gymman.fitness.DateUtils;
import gymman.fitness.Exercise;
import gymman.fitness.Goal;
import gymman.fitness.TrainingProgram;
import gymman.fitness.TrainingProgramPlanRepository;
import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;

/**
 * Class to create the training program interface controller.
 * It will get the data from the instructor interface and will
 * upload them in the view.
 *
 */
public class TrainingProgramController implements Controller {
    /** navigation service. */
    private final NavigationService nav;
    /** repository of all the training programs. */
    private final TrainingProgramPlanRepository programsRepo;

    /** View Labels. **/
    @FXML private Label customerName, contactLabel, cfLabel, typeLabel, durationLabel, goalLabel, validFromLabel, validToLabel, instructorLabel;
    /** training program container. **/
    @FXML private AnchorPane programAnchorPane;
    /** exercise container. **/
    @FXML private FlowPane exContainer;

    /** alert window. */
    private final Alert noProgramAlert  = new Alert(AlertType.WARNING,
                                                             "Questo cliente non ha una scheda d'allenamento.\n"
                                                           + "Vorresti compilare una nuova ?!",
                                                            ButtonType.YES, ButtonType.NO);
    /**
     * Constructor to create the TrainingProgram Controller.
     * @param nav : the navigation service passed to all controllers
     * @param programsRepo : the repository of all training programs
     *
     */
    public TrainingProgramController(final NavigationService nav, final TrainingProgramPlanRepository programsRepo) {
        this.nav = nav;
        this.programsRepo = programsRepo;
    }


    @Override
    public final void onDisplay() {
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


        if (Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            final String type = String.class.cast(typeObj);
            final Integer duration = Integer.class.cast(durationObj);

            /* check if the customer has a training program
             * upload the data or ask the istructor to compile a new one */
            if (!hasTrainingProgram(customer.getUsername())) {
                askToCompileProgram();
            } else {
                 /* Customer has the training program. Going to upload all the data to the view */
                final Goal goal = getTrainingProgramPlanOf(customer.getUsername()).get().getGoal();
                final String validFrom = DateUtils.parseDateToString(getTrainingProgramPlanOf(customer.getUsername()).get().getValidFrom());
                final String validTo = DateUtils.parseDateToString(getTrainingProgramPlanOf(customer.getUsername()).get().getValidTo());

                this.customerName.setText(customer.getFirstname() + " " + customer.getLastname());
                this.contactLabel.setText(customer.getTelephoneNumber());
                this.cfLabel.setText(customer.getFiscalCode());
                this.typeLabel.setText(type);
                this.durationLabel.setText(duration.toString() + " giorni");
                this.goalLabel.setText(goal.toString());
                this.validFromLabel.setText(validFrom);
                this.validToLabel.setText(validTo);
                this.instructorLabel.setText("To be implemented");
            }
            /* Clean the exercise container if there is any exercise,
             * and upload the new ones. */
            if (this.exContainer.getChildren().size() > 0) {
                this.exContainer.getChildren().removeAll(this.exContainer.getChildren());
            }
            getExercisesOf(customer.getUsername()).stream().forEach(exercise -> uploadExercise(exercise));
        }

    }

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

    private Set<Exercise> getExercisesOf(final String username) {
         if (hasTrainingProgram(username)) {
             return this.programsRepo.getByUsername(username).get().getExercises();
        } else {
            return new HashSet<>();
        }
    }

}
