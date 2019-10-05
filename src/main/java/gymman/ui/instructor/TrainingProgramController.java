package gymman.ui.instructor;

import java.text.SimpleDateFormat;
import java.util.Date;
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


    @FXML
    private Label customerName, contactLabel, codicefiscaleLabel, typeLabel, durationLabel,
                  goalLabel, validFromLabel, validToLabel, instructorNameLabel;

    @FXML
    private AnchorPane trainingProgramAnchorPane;

    @FXML private FlowPane exercisesContainer;



    @FXML
    public void initialize() {
        System.out.println("Initilaize");
        //uploadCustomerDataToView();
    }


    @Override
    public void onDisplay() {

        System.out.println("Display");
        uploadCustomerDataToView();
    }

    @FXML
    public void editTrainingProgram() {
        System.out.println("The data in nav: "+this.nav.getNavParams());
        this.nav.navigate("editTrainingProgram");
    }

    private void uploadCustomerDataToView() {
        if(this.exercisesContainer.getChildren().size()>0) {
            this.exercisesContainer.getChildren().removeAll(this.exercisesContainer.getChildren());
        }
        final Object customerObj = this.nav.getNavParams().get("selectedCustomer");
        final Object durationObj = this.nav.getNavParams().get("duration");
        final Object typeObj = this.nav.getNavParams().get("type");

        if(Customer.class.isInstance(customerObj)) {
            final Customer customer = Customer.class.cast(customerObj);
            if (!hasTrainingProgram(customer.getUsername())) {
                sendDataToController(customer, String.class.cast(typeObj), Integer.class.cast(durationObj));
                askToCompileProgram();
            } else {
                sendDataToController(customer, String.class.cast(typeObj), Integer.class.cast(durationObj));
                this.customerName.setText(customer.getFirstname()+ " " +customer.getLastname());
                this.contactLabel.setText(customer.getTelephoneNumber());
                this.codicefiscaleLabel.setText(customer.getFiscalCode());
                this.typeLabel.setText(String.class.cast(typeObj));
                this.durationLabel.setText(Integer.class.cast(durationObj).toString());
                this.goalLabel.setText(getTrainingProgramPlanOf(customer.getUsername()).get().getGoal().toString());
                this.validFromLabel.setText(parseDateToString(getTrainingProgramPlanOf(customer.getUsername()).get().getValidFrom()));
                this.validToLabel.setText(parseDateToString(getTrainingProgramPlanOf(customer.getUsername()).get().getValidTo()));
                this.instructorNameLabel.setText("To be implemented");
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
            System.out.println("Adding new TP");
            compileTrainingProgram();
        } else {
            System.out.println("NO new TP");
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
        System.out.println("Entered on TP : " + ex.getName());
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
             return this.trainingProgramRepo.getByUsername(username).get().getExercises();
         }else {
            return new HashSet<>();
        }
    }

}
