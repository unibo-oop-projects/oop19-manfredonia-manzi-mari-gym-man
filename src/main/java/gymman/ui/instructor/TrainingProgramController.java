package gymman.ui.instructor;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import gymman.customers.*;
import gymman.fitness.*;
import gymman.ui.*;
import gymman.ui.navigation.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;

public class TrainingProgramController implements Controller{

    private final NavigationService nav;
    private final TrainingProgramPlanRepository trainingProgramRepo;
    private final Alert noTrainingProgramAlert  = new Alert(AlertType.WARNING,"This customer hasn't a training program.");


    public TrainingProgramController(NavigationService nav, TrainingProgramPlanRepository trainingProgramRepo) {
        this.nav = nav;
        this.trainingProgramRepo = trainingProgramRepo;
    }


    @FXML
    private Label customerName, contactLabel, codicefiscaleLabel, typeLabel, durationLabel,
                  goalLabel, validFromLabel, validToLabel, instructorNameLabel;

    @FXML
    private AnchorPane trainingProgramAnchorPane;

    @FXML private FlowPane exercisesContainer;


    @FXML
    public void initialize() {
        uploadCustomerDataToView();
    }


    @Override
    public void onDisplay() {
        uploadCustomerDataToView();
    }


    public void uploadCustomerDataToView() {
        final Object customerObj = this.nav.getNavParams().get("selectedCustomer");
        final Object durationObj = this.nav.getNavParams().get("duration");
        final Object typeObj = this.nav.getNavParams().get("type");

        if(Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            if(!hasTrainingProgram(customer.getUsername())) {
                this.noTrainingProgramAlert.showAndWait();
                this.nav.back();
            }else {
                this.customerName.setText(customer.getFirstname()+ " " +customer.getLastname());
                this.contactLabel.setText(customer.getTelephoneNumber());
                this.codicefiscaleLabel.setText(customer.getFiscalCode());
                this.typeLabel.setText(String.class.cast(typeObj));
                this.durationLabel.setText(String.class.cast(durationObj));
                this.goalLabel.setText(getTrainingProgramPlanOf(customer.getUsername()).get().getGoal().toString());
                this.validFromLabel.setText(parseDateToString(getTrainingProgramPlanOf(customer.getUsername()).get().getValidFrom()));
                this.validToLabel.setText(parseDateToString(getTrainingProgramPlanOf(customer.getUsername()).get().getValidTo()));
                this.instructorNameLabel.setText("To be implemented");
            }

            getExercisesOf(customer.getUsername()).stream().forEach(exercise -> uploadExercise(exercise));
        }

    }


    private void uploadExercise(Exercise ex) {
        ExerciseController exercise = new ExerciseController();
        this.exercisesContainer.getChildren().add(exercise.loadExercises(ex));
    }


    private boolean hasTrainingProgram(String username) {
        return this.trainingProgramRepo.getByUsername(username).isPresent();
    }


    private static String parseDateToString(Date d) {
        return new SimpleDateFormat("MM/dd/yyyy").format(d);
    }


    private Optional<TrainingProgram> getTrainingProgramPlanOf(String username) {
          return this.trainingProgramRepo.getByUsername(username);
    }


    private Set<Exercise> getExercisesOf(String username){
         if(hasTrainingProgram(username)) {
             System.out.println(username +"   ---> " + hasTrainingProgram(username) +"  " +this.trainingProgramRepo.getByUsername(username).get().getExercises());
             return this.trainingProgramRepo.getByUsername(username).get().getExercises();
         }else {
            return new HashSet<>();
        }
    }

}
