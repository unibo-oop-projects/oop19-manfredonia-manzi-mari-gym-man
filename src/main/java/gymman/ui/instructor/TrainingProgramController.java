package gymman.ui.instructor;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import gymman.customers.*;
import gymman.fitness.*;
import gymman.ui.Controller;
import gymman.ui.navigation.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;

public class TrainingProgramController implements Controller{

    private final NavigationService nav;
    private final TrainingProgramPlanRepository trainingProgramRepo;
    private final Alert noTrainingProgramAlert  = new Alert(AlertType.WARNING,
                                                           "This customer hasn't any training program. Do you want to compile his Training Program ?!",
                                                            ButtonType.YES, ButtonType.NO);

    public TrainingProgramController(NavigationService nav, TrainingProgramPlanRepository trainingProgramRepo) {
        this.nav = nav;
        this.trainingProgramRepo = trainingProgramRepo;
    }


    @FXML private Label customerName, contactLabel, codicefiscaleLabel, typeLabel, durationLabel, goalLabel, validFromLabel, validToLabel, instructorNameLabel;

    @FXML private AnchorPane trainingProgramAnchorPane;

    @FXML private FlowPane exercisesContainer;


    @FXML
    public void initialize() {
    }

    @Override
    public void onDisplay() {
        uploadCustomerDataToView();
    }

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
                this.codicefiscaleLabel.setText(customer.getFiscalCode());
                this.typeLabel.setText(type);
                this.durationLabel.setText(duration.toString());
                this.goalLabel.setText(goal.toString());
                this.validFromLabel.setText(validFrom);
                this.validToLabel.setText(validTo);
                this.instructorNameLabel.setText("To be implemented");
            }
            if(this.exercisesContainer.getChildren().size()>0) {
                this.exercisesContainer.getChildren().removeAll(this.exercisesContainer.getChildren());
            }
            getExercisesOf(customer.getUsername()).stream().forEach(exercise -> uploadExercise(exercise));
        }

    }

    private void sendDataToController(Customer c, String type, int duration) {
            this.nav.getNavParams().set("customer", c);
            this.nav.getNavParams().set("type", type);
            this.nav.getNavParams().set("duration", duration);

    }

    private void askToCompileProgram() {
        Optional<ButtonType> result = this.noTrainingProgramAlert.showAndWait();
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

    private void uploadExercise(Exercise ex) {
        ExerciseController exercise = new ExerciseController();
        this.exercisesContainer.getChildren().add(exercise.loadExercises(ex));
    }

    private boolean hasTrainingProgram(String username) {
        return this.trainingProgramRepo.getByUsername(username).isPresent();
    }

    private Optional<TrainingProgram> getTrainingProgramPlanOf(String username) {
        return this.trainingProgramRepo.getByUsername(username);
    }

    private Set<Exercise> getExercisesOf(String username){
         if(hasTrainingProgram(username)) {
             return this.trainingProgramRepo.getByUsername(username).get().getExercises();
        } else {
            return new HashSet<>();
        }
    }

}
