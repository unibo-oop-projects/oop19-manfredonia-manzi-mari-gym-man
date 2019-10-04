package gymman.ui.instructor;

import java.util.*;
import java.util.stream.*;

import gymman.common.DuplicateEntityException;
import gymman.customers.*;
import gymman.fitness.*;
import gymman.ui.*;
import gymman.ui.navigation.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.collections.*;


public class CompileTrainingProgramController implements Controller{

    private final NavigationService nav;
    private final TrainingProgramPlanRepository trainingProgramRepo;

    private final static int MIN_VALIDATION_DAYS = 1;

    public CompileTrainingProgramController(NavigationService nav, TrainingProgramPlanRepository trainingProgramRepo) {
        this.nav = nav;
        this.trainingProgramRepo = trainingProgramRepo;
    }


    List<Exercise> exercises = new ArrayList<>();

    private static int subscriptionDuration = 0;

    @FXML
    private Label nameLabel, contactLabel, typeLabel, instructorLabel, durationLabel, secondsLabel, repetitionLabel, exSizeLabel;

    @FXML
    private DatePicker fromDateP, toDateP;

    @FXML
    private ComboBox<String> goalCombo, categoryCombo, typeCombo, metricCombo, secondsCombo, setCombo, repetitionCombo;

    @FXML
    private Button addButton, saveButton, cancelButton;

    @FXML
    private TextField exerciseTextField;

    private Customer customer;

    @FXML
    public void initialize() {}


    private void updateView() {
        final Object customerObj = this.nav.getNavParams().get("customer");
        final Object typeObj = this.nav.getNavParams().get("type");
        subscriptionDuration = Integer.class.cast(this.nav.getNavParams().get("duration"));

        if(Customer.class.isInstance(customerObj)) {
            this.customer = Customer.class.cast(customerObj);
            this.nav.getNavParams().set("customer", this.customer);
        }
            this.nameLabel.setText(customer.getFirstname()+ " " + customer.getLastname());
            this.contactLabel.setText(customer.getTelephoneNumber());
            this.typeLabel.setText(String.class.cast(typeObj));
            this.instructorLabel.setText("Mister Giusepppppe");

            this.goalCombo
                .setItems(FXCollections.observableArrayList(Arrays.asList(Goal.values())
                        .stream().map(Goal::toString).collect(Collectors.toList())));

            this.categoryCombo
                .setItems(FXCollections.observableArrayList(Arrays.asList(Category.values())
                    .stream().map(Category::toString).collect(Collectors.toList())));

            this.typeCombo
            .setItems(FXCollections.observableArrayList(Arrays.asList(Category.Type.values())
                .stream().map(Category.Type::toString).collect(Collectors.toList())));

            this.metricCombo
                .setItems(FXCollections.observableArrayList(Arrays.asList(Metric.MetricType.values())
                        .stream().map(Metric.MetricType::toString).collect(Collectors.toList())));
           // this.metricCombo.addA


            this.secondsCombo
                .setItems(FXCollections.observableArrayList(Arrays.asList("30","60", "90", "120", "150", "180", "210")));

            this.setCombo
                .setItems(FXCollections.observableArrayList(Arrays.asList("1", "2", "3", "4", "5", "6", "7", "8", "9", "10")));

            this.repetitionCombo
                .setItems(FXCollections.observableArrayList(Arrays.asList( "3", "5", "8", "10", "12", "15")));

            this.exSizeLabel.setText("0");

    }

    @FXML
    public void saveTrainingProgram() throws DuplicateEntityException {
        this.goalCombo.setStyle("");

        if (!areInfoFieldsSelected()) {

        }else {
            if(this.exercises.size() == 0) {
                Alert alert = new Alert(AlertType.WARNING, "Training Program should have at least one exercise", ButtonType.OK);
                alert.showAndWait();
            }else {
                    Alert alert = new Alert(AlertType.CONFIRMATION,  "Confirm this training program", ButtonType.YES, ButtonType.NO);
                    alert.showAndWait();
                    if(alert.getResult().equals(ButtonType.YES)) {
                        TrainingProgram tp = new TrainingProgram.TrainingProgramBuilder()
                                    .customer(customer)
                                    .goal(getGoal(this.goalCombo.getValue().toString()))
                                    .periodValidationFrom(DateUtils.convertToDateViaInstant(this.fromDateP.getValue()))
                                    .periodValidationTo(DateUtils.convertToDateViaInstant(this.toDateP.getValue()))
                                    .buildTrainingProgramPlan();
                    this.exercises.forEach((exercise) -> tp.addNewExercise(exercise));
                    this.exercises = new ArrayList<>();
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

    @FXML
    public void addExercise() {
        this.categoryCombo.setStyle("");
        this.typeCombo.setStyle("");
        this.metricCombo.setStyle("");
        this.secondsCombo.setStyle("");
        this.setCombo.setStyle("");
        this.repetitionCombo.setStyle("");

        Metric exerciseMetric;

        if (!areExerciseFieldsSelected()) {

        }else {
            if(getSelectedMetric().equals("with timer")) {
                exerciseMetric = ExecutionMetric.withTimer(Integer.valueOf(this.setCombo.getValue()), Integer.valueOf(this.secondsCombo.getValue()));
            } else {
                 exerciseMetric = ExecutionMetric.withRepetitions(Integer.valueOf(this.setCombo.getValue()), Integer.valueOf(this.repetitionCombo.getValue()));
            }

            Exercise ex = new Exercise.ExerciseBuilder()
                                .name(this.exerciseTextField.getText())
                                .executionMetric(exerciseMetric)
                                .category(getCategory(this.categoryCombo.getValue()))
                                .buildExercise();
            this.exercises.add(ex);
            this.exSizeLabel.setText(Integer.toString(this.exercises.size()));
            resetExerciseFields();
           }
    }

    @FXML
    public void backToInstructorPage() {
        resetAllFields();
        this.nav.navigate("instructor");
    }

    @FXML
    public void isPeriodValidationCorrect() {
       if(DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue())< MIN_VALIDATION_DAYS|| DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue())> Long.valueOf(subscriptionDuration) ) {
            System.out.println(DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue()) +" vs "+ Long.valueOf(subscriptionDuration) );
            this.highlight(this.fromDateP);
            this.highlight(this.toDateP);
            Alert alert = new Alert(AlertType.WARNING, "Training Program Validation period is not correct", ButtonType.OK);
            alert.showAndWait();
        }else {
            this.durationLabel.setText(DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue()) + "days");
        }
    }

    private Category getCategory(String category) {
         if(category.equals("Cardio")) {
             return Category.CARDIO;
         }else {
             if(category.equals("Core")) {
                 return Category.CORE;
             }else {
                 if(category.equals("Full body")) {
                     return Category.FULL_BODY;
                 }else {
                     if(category.equals("Functional training")) {
                         return Category.FUNCTIONAL_TRAINING;
                     }else {
                         if(category.equals("Own body weight")) {
                             return Category.OWN_BODY_WEIGHT;
                         }else {
                             if(category.equals("Stretchingt")) {
                                 return Category.STRETCHING;
                             }else {
                                 if(category.equals("Toning")) {
                                     return Category.TONING;
                                 }
                             }
                         }
                     }
                 }
             }

         }
         return null;
    }

    private Goal getGoal(String goal) {
        if (goal.equals("gain_strength")) {
            return Goal.GAIN_STRENGTH;
        } else {
            if (goal.equals("increase_muscle_size")) {
                return Goal.INCREASE_MUSCLE_SIZE;
            } else {
                if (goal.equals("defenition")) {
                    return Goal.DEFENITION;
                } else {
                    if (goal.equals("slimming")) {
                        return Goal.SLIMMING;
                    } else {
                        if (goal.equals("build_muscle")) {
                            return Goal.BUILD_MUSCLE;
                        }
                    }
                }
            }
        }

        return null;
    }

    @FXML
    public void hideOnSelectedMetric() {
        if(this.metricCombo.getValue()!=null && this.metricCombo.getValue() == "with timer") {
            this.secondsLabel.setVisible(true);
            this.secondsCombo.setDisable(false);
            this.repetitionLabel.setVisible(false);
            this.repetitionCombo.setDisable(true);
        }else {
            this.secondsLabel.setVisible(false);
            this.secondsCombo.setDisable(true);
            this.repetitionLabel.setVisible(true);
            this.repetitionCombo.setDisable(false);
        }
    }

    private String getSelectedMetric() {
        return this.metricCombo.getValue();
    }

    public void highlight(Control cont) {
        cont.setStyle("-fx-border-color: red");
    }

    public boolean areInfoFieldsSelected() {
        boolean tmp = true;
        String error = "Alcuni campi non sono stati compilati\n";


        if (this.fromDateP.getValue() == null) {
            this.highlight(this.fromDateP);
            error += " from date \n";
            tmp = false;
        }
        if (this.toDateP.getValue() == null) {
            this.highlight(this.toDateP);
            error += " to date \n";
            tmp = false;
        }

        if (this.goalCombo.getValue() == null) {
            this.highlight(this.goalCombo);
            error += " goal \n";
            tmp = false;
        }

        if (!tmp) {
            Alert alert = new Alert(AlertType.WARNING, error, ButtonType.OK);
            alert.showAndWait();
            return false;
        } else {
            return true;
        }

    }

    public boolean areExerciseFieldsSelected() {
        boolean tmp = true;
        String error = "Alcuni campi non sono stati compilati\n";

        if (this.exerciseTextField.getText().equals("")) {
            this.highlight(this.exerciseTextField);
            error += " name \n";
            tmp = false;
        }
        if (this.categoryCombo.getValue() == null) {
            this.highlight(this.categoryCombo);
            error += " category \n";
            tmp = false;
        }
        if (this.typeCombo.getValue() == null) {
            this.highlight(this.typeCombo);
            error += " type \n";
            tmp = false;
        }
        if (this.metricCombo.getValue() == null) {
            this.highlight(this.metricCombo);
            error += " metric \n";
            tmp = false;
        }
        if (getSelectedMetric().equals("with timer") && this.secondsCombo.getValue() == null) {
            this.highlight(this.secondsCombo);
            error += " minute \n";
            tmp = false;
        }
        if (this.setCombo.getValue() == null) {
            this.highlight(this.setCombo);
            error += " sets \n";
            tmp = false;
        }
        if (getSelectedMetric().equals("with repetitions") && this.repetitionCombo.getValue() == null) {
            this.highlight(this.repetitionCombo);
            error += " repetitions \n";
            tmp = false;
        }
        if (!tmp) {
            Alert alert = new Alert(AlertType.WARNING, error, ButtonType.OK);
            alert.showAndWait();
            return false;
        } else {
            return true;
        }


    }

    private void resetAllFields() {
        /* Info fields */
        this.goalCombo.setValue(null);
        this.fromDateP.getEditor().clear();
        this.toDateP.getEditor().clear();
        resetExerciseFields();
    }

    private void resetExerciseFields() {
        /* Exercise fields */
        this.exerciseTextField.setText("");
        this.categoryCombo.setValue(null);
        this.metricCombo.setValue(null);
        this.typeCombo.setValue(null);
        this.setCombo.setValue(null);

        this.secondsCombo.setValue(null);
        this.secondsCombo.setDisable(false);
        this.secondsLabel.setVisible(true);

        this.repetitionCombo.setValue(null);
        this.repetitionCombo.setDisable(false);
        this.repetitionLabel.setVisible(true);
    }

    @Override
    public void onDisplay() {
        updateView();
    }

}
