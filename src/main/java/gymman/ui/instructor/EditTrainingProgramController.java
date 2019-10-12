package gymman.ui.instructor;

import java.util.*;

import gymman.auth.AuthService;
import gymman.auth.NotLoggedInException;
import gymman.auth.Permission;
import gymman.auth.PermissionImpl;
import gymman.common.DuplicateEntityException;
import gymman.fitness.*;
import gymman.ui.*;
import gymman.ui.navigation.*;
import javafx.collections.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.*;
import lombok.*;


public class EditTrainingProgramController extends AbstractModifyProgramController {

    private final AuthService authService;

    private TableColumn<Exercise, String> nameCol;
    private TableColumn<Exercise, String> categoryCol;
    private TableColumn<Exercise, String> typeCol;
    private TableColumn<Exercise, String> metricCol;
    private TableColumn<Exercise, Void> deleteCol;

    @Getter @Setter private TrainingProgram  trainingProgram;
    @Getter private Set<Exercise> deletedEx = new HashSet<>();

    private Permission editProgram = new PermissionImpl("edit_program", "Modifica la scheda dell'allenamento");
    private Permission addExercise = new PermissionImpl("add_exercise", "Aggiungi un nuovo esercizio");
    private Permission deleteExercise = new PermissionImpl("delete_exercise", "Cancelli un esercizio");

    public EditTrainingProgramController(
            final NavigationService nav,
            final TrainingProgramPlanRepository trainingProgramRepo,
            final AuthService auth
    ) {
        super(nav, trainingProgramRepo);
        this.authService = auth;
        this.authService.registerPermission(editProgram);
        this.authService.registerPermission(addExercise);
        this.authService.registerPermission(deleteExercise);
    }

    @FXML
    private TableView<Exercise> exercisesTable;

    @FXML Button saveButton;

    @FXML
    public void initialize() throws NotLoggedInException {

        //EmployeeRepository employeeRepo = new EmployeeRepositoryImpl();
        //User user = this.authService.getLoggedInUser();

        //user.get
        //Employee empoloyee =  employeeRepo.get(user.getUsername()).get();


        saveButton.setVisible(false);

        nameCol = new TableColumn<Exercise, String>("Name");
        categoryCol = new TableColumn<Exercise, String>("Category");
        typeCol = new TableColumn<Exercise, String>("Type");
        metricCol = new TableColumn<Exercise, String>("Metric");
        deleteCol = new TableColumn<Exercise, Void>("");

        nameCol.setCellValueFactory(new PropertyValueFactory<Exercise, String>("name"));
        categoryCol.setCellValueFactory(new PropertyValueFactory<Exercise, String>("category"));
        typeCol.setCellValueFactory(new PropertyValueFactory<Exercise, String>("type"));
        metricCol.setCellValueFactory(new PropertyValueFactory<Exercise, String>("executionMetric"));

        this.exercisesTable.getColumns().addAll(nameCol,categoryCol,typeCol,metricCol, deleteCol);

    }

    @FXML
    public void addExerciseToTable() {
        addExercise();
        this.exercisesTable.setItems(FXCollections.observableArrayList(getAllExercises()));
    }

    private ObservableList<Exercise> getExercises(List<Exercise> exList) {
           return FXCollections.observableArrayList(exList);
    }



    @Override
    public void onDisplay() {
        this.deletedEx = new HashSet<>();
        updateView();
        if(this.getCustomer()!= null) {
            this.setTrainingProgram(trainingProgramRepo.getByUsername(getCustomer().getUsername()).get());
        }else {
            this.nav.navigate("instructor");
        }

        fromDateP.setValue(DateUtils.convertToLocalDateViaInstant(trainingProgram.getValidFrom()));
        toDateP.setValue(DateUtils.convertToLocalDateViaInstant(trainingProgram.getValidTo()));
        durationLabel.setText(String.valueOf(DateUtils.daysBetweenDates(trainingProgram.getValidFrom(), trainingProgram.getValidTo())));
        goalCombo.setValue(trainingProgram.getGoal().toString());

        if(this.getAllExercises().size()==0) {
            addExerciesToList(trainingProgram.getExercises());
        }
        this.exercisesTable.setItems(getExercises(getAllExercises()));
        this.exSizeLabel.setText(String.valueOf(getAllExercises().size()));

        ButtonsCellFactory<Exercise> buttonsFactory = new ButtonsCellFactory<>(0, 0);

        buttonsFactory.addButton("Delete", ex -> {
            saveButton.setVisible(true);
            deletedEx.add(ex);
            this.exSizeLabel.setText(String.valueOf(getAllExercises().size()-getDeletedEx().size()));
            exercisesTable.getItems().remove(ex);
        });

        deleteCol.setCellFactory(buttonsFactory.getFactory());
    }

    public void saveEditedTrainingProgram() throws DuplicateEntityException {
        trainingProgramRepo.remove(trainingProgram);

        removeExercises(deletedEx);
        saveButton.setVisible(true);

        if (!areInfoFieldsSelected()) {

        } else {
            Alert alert = new Alert(AlertType.CONFIRMATION, "Confermi questa scheda d'allenamento ?", ButtonType.YES, ButtonType.NO);
            alert.showAndWait();
            if (alert.getResult().equals(ButtonType.YES)) {



                final TrainingProgram tp = new TrainingProgram.TrainingProgramBuilder()
                        .customer(getCustomer())
                        .goal(this.getGoal(this.goalCombo.getValue().toString()))
                        .periodValidationFrom(DateUtils.convertToDateViaInstant(this.fromDateP.getValue()))
                        .periodValidationTo(DateUtils.convertToDateViaInstant(this.toDateP.getValue()))
                        .buildTrainingProgramPlan();
                getAllExercises().forEach((exercise) -> tp.addNewExercise(exercise));
                getAllExercises().removeAll(getAllExercises());
                this.trainingProgramRepo.add(tp);
            } else if (alert.getResult().equals(ButtonType.NO)) {
                resetExerciseFields();
                this.nav.navigate("instructor");
            }
        }

        resetExerciseFields();
        this.nav.navigate("instructor");
    }

}
