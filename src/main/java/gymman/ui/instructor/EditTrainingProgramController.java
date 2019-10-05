package gymman.ui.instructor;

import gymman.customers.Customer;
import gymman.fitness.*;
import gymman.ui.*;
import gymman.ui.navigation.*;
import javafx.collections.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.input.*;

public class EditTrainingProgramController implements Controller {

    private final NavigationService nav;
    private final TrainingProgramPlanRepository trainingProgramRepo;
    private ObservableList<Customer> exercisesList = FXCollections.observableArrayList();


    public EditTrainingProgramController(NavigationService nav, TrainingProgramPlanRepository trainingProgramRepo) {
        this.nav = nav;
        this.trainingProgramRepo = trainingProgramRepo;
    }

    TableColumn<Exercise, String> nameCol;
    TableColumn<Exercise, String> categoryCol;
    TableColumn<Exercise, String> typeCol;
    TableColumn<Exercise, String> metricCol;
    TableColumn<Exercise, Void> deleteCol;

    @FXML
    private TextField exerciseTextField;
    @FXML
    private ComboBox<String> goalCombo, categoryCombo, typeCombo, metricCombo, secondsCombo, setCombo, repetitionCombo;


    @FXML
    private TableView<Exercise> exercisesTable;

    @FXML
    public void initialize() {
        nameCol = new TableColumn<Exercise, String>("Name");
        categoryCol = new TableColumn<Exercise, String>("Category");
        typeCol = new TableColumn<Exercise, String>("Type");
        metricCol = new TableColumn<Exercise, String>("Metric");
        deleteCol = new TableColumn<Exercise, Void>("");;


        nameCol.setCellValueFactory(new PropertyValueFactory<Exercise, String>("name"));
        categoryCol.setCellValueFactory(new PropertyValueFactory<Exercise, String>("category"));
        typeCol.setCellValueFactory(new PropertyValueFactory<Exercise, String>("type"));
        metricCol.setCellValueFactory(new PropertyValueFactory<Exercise, String>("executionMetric"));
        attachListenerToRows();
        this.exercisesTable.getColumns().addAll(nameCol,categoryCol,typeCol,metricCol, deleteCol);

    }

    private ObservableList<Exercise> getExercises(TrainingProgram tp){
        return  FXCollections.observableArrayList(tp.getExercises());
    }

    private void attachListenerToRows() {
        this.exercisesTable.setRowFactory(t-> {
            TableRow<Exercise> row = new TableRow<>();
            row.setOnMouseClicked( event ->{
                if(!row.isEmpty() && event.getButton()== MouseButton.PRIMARY) {
                    System.out.println("Name: " + row.getItem().getName());
                }
            });
            return row;
        });

    }

    @Override
    public void onDisplay() {
        final Object customerObj = this.nav.getNavParams().get("customer");
        final Customer customer = Customer.class.cast(customerObj);
        TrainingProgram tp = trainingProgramRepo.getByUsername(customer.getUsername()).get();
        this.exercisesTable.setItems(getExercises(tp));

        ButtonsCellFactory<Exercise> buttonsFactory  = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Delete", ex -> {
            tp.getExercises().remove(ex);
            exercisesTable.getItems().remove(ex);
        });

        deleteCol.setCellFactory(buttonsFactory.getFactory());
    }

    @FXML
    public void isPeriodValidationCorrect() {
       /*if(DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue())< MIN_VALIDATION_DAYS|| DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue())> Long.valueOf(subscriptionDuration) ) {
            System.out.println(DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue()) +" vs "+ Long.valueOf(subscriptionDuration) );
            this.highlight(this.fromDateP);
            this.highlight(this.toDateP);
            Alert alert = new Alert(AlertType.WARNING, "Training Program Validation period is not correct", ButtonType.OK);
            alert.showAndWait();
        }else {
            this.durationLabel.setText(DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue()) + "days");
        } */
    }

    @FXML
    public void addExercise() {
       /*if(DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue())< MIN_VALIDATION_DAYS|| DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue())> Long.valueOf(subscriptionDuration) ) {
            System.out.println(DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue()) +" vs "+ Long.valueOf(subscriptionDuration) );
            this.highlight(this.fromDateP);
            this.highlight(this.toDateP);
            Alert alert = new Alert(AlertType.WARNING, "Training Program Validation period is not correct", ButtonType.OK);
            alert.showAndWait();
        }else {
            this.durationLabel.setText(DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue()) + "days");
        } */
    }

    public void hideOnSelectedMetric() {

    }
    public void saveTrainingProgram() {

    }
    public void backToInstructorPage(){

    }
}
