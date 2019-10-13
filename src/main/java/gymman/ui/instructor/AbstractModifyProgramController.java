package gymman.ui.instructor;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

import gymman.customers.*;
import gymman.fitness.*;
import gymman.ui.*;
import gymman.ui.navigation.*;
import javafx.collections.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.Alert.*;
import lombok.*;

/**
 * Abstract class to offer the basic functionalities
 * to add, remove or edit a training program.
 * Loads the view components and updates the view.
 *
 */
public abstract class AbstractModifyProgramController implements Controller {
    /** navigation service to make possible the controllers communication. */
    @Getter @Setter private NavigationService nav;
    /** repository of all training programs. */
    @Getter @Setter private TrainingProgramPlanRepository trainingProgramRepo;

    private static final int MIN_VALIDATION_DAYS = 1;
    private static int subscriptionDuration = 0;

    @Getter @Setter private LocalDate sinceDate;
    @Getter @Setter private Customer customer;
    @Getter private List<Exercise> allExercises = new ArrayList<>();

    private static ObservableList<String> seconds = FXCollections.observableArrayList(Arrays.asList("30", "60", "90", "120", "150", "180", "210"));
    private static ObservableList<String> sets = FXCollections.observableArrayList(Arrays.asList("1", "2", "3", "4", "5", "6", "7", "8", "9", "10"));
    private static ObservableList<String> repetitions =  FXCollections.observableArrayList(Arrays.asList("3", "5", "8", "10", "12", "15"));

    /** view Combo boxes. */
    @FXML protected ComboBox<String> goalCombo, categoryCombo, typeCombo, metricCombo, secondsCombo, setCombo, repetitionCombo;
    /** view labels. */
    @FXML protected Label nameLabel, contactLabel, typeLabel, instructorLabel, durationLabel, secondsLabel, repetitionLabel, exSizeLabel;
    /** view text fields. */
    @FXML protected TextField exerciseTextField;
    /** view date pickers. */
    @FXML protected DatePicker fromDateP, toDateP;

    /**
     * Constructor setting navigation service and the training programs repository.
     * @param nav : navigation service
     * @param trainingProgramRepo : training programs repository
     */
    public AbstractModifyProgramController(final NavigationService nav, final TrainingProgramPlanRepository trainingProgramRepo) {
        this.nav = nav;
        this.trainingProgramRepo = trainingProgramRepo;
    }

    @Override
    public void onDisplay() {
        updateView();
    }

    /**
     * Method to update the view any time a controller is called.
     * Sets and uploads the view fields to default values.
     */
    protected void updateView() {
        this.setCustomer(Customer.class.cast(this.nav.getNavParams().getWithoutRemoving("customer")));

        sinceDate = LocalDate.class.cast(this.nav.getNavParams().getWithoutRemoving("sinceDate"));
        subscriptionDuration = Integer.class.cast(this.nav.getNavParams().getWithoutRemoving("duration"));

        String type = String.class.cast(this.nav.getNavParams().getWithoutRemoving("type"));
        //LocalDate toDate = DateUtils.addDays(sinceDate, subscriptionDuration);


        this.nameLabel.setText(customer.getFirstname() + " " + customer.getLastname());
        this.contactLabel.setText(customer.getTelephoneNumber());
        this.typeLabel.setText(type);
        this.instructorLabel.setText("Mister Giusepppppe");

        this.goalCombo.setItems(FXCollections.observableArrayList(Arrays.asList(Goal.values())
                      .stream().map(Goal::toString).collect(Collectors.toList())));

        this.categoryCombo.setItems(FXCollections.observableArrayList(Arrays.asList(Category.values())
                      .stream().map(Category::toString).collect(Collectors.toList())));

        this.typeCombo.setItems(FXCollections.observableArrayList(Arrays.asList(Category.Type.values())
                      .stream().map(Category.Type::toString).collect(Collectors.toList())));

        this.metricCombo.setItems(FXCollections.observableArrayList(Arrays.asList(Metric.MetricType.values())
                      .stream().map(Metric.MetricType::toString).collect(Collectors.toList())));

        this.fromDateP.setValue(sinceDate);

        this.secondsCombo.setItems(seconds);

        this.setCombo.setItems(sets);

        this.repetitionCombo.setItems(repetitions);

        this.durationLabel.setText(" - ");
        this.exSizeLabel.setText("0");
    }

    /**
     * Method to add a new exercise to the list of exercises. It will be
     * added to the list after verifying that the fields have been
     * completed correctly. If user does't click save, it will not be
     * added to the training program.
     */
    @FXML
    public void addExercise() {
        setDefaultStyle();
        if (!areExerciseFieldsSelected()) {
            String errorOnFields = "I campi non compilati correttamente.";
            Alert alert = new Alert(AlertType.WARNING, errorOnFields, ButtonType.OK);
            alert.showAndWait();
        } else {
            final Metric exerciseMetric;
            if (getSelectedMetric().equals("with timer")) {
                exerciseMetric = ExecutionMetric.withTimer(
                        Integer.valueOf(this.setCombo.getValue()),
                        Integer.valueOf(this.secondsCombo.getValue()));
            } else {
                exerciseMetric = ExecutionMetric.withRepetitions(
                        Integer.valueOf(this.setCombo.getValue()),
                        Integer.valueOf(this.repetitionCombo.getValue()));
            }
            final Exercise ex = new Exercise.ExerciseBuilder()
                    .name(this.exerciseTextField.getText())
                    .executionMetric(exerciseMetric)
                    .category(getCategory(this.categoryCombo.getValue()))
                    .buildExercise();
            this.allExercises.add(ex);
            this.exSizeLabel.setText(Integer.toString(this.allExercises.size()));
            resetExerciseFields();
        }
    }

    /**
     * If the user click cancel button, it will turn the view
     * to the instructor interface without saving the edits.
     */
    @FXML
    public void backToInstructorPage() {
        resetAllFields();
        this.nav.navigate("instructor");
    }

    /**
     * Method to check if the training program period is correct with... :
     * 1- membership period
     * 2- minimum days required to be valid
     * 3- the start and the finish day are specified correctly
     */
    @FXML
    public void isPeriodValidationCorrect() {
       if (this.fromDateP.getValue() == null || this.toDateP.getValue() == null ||                                                      /* no dates selected */
            DateUtils.daysBetweenLocalDates(getSinceDate(), this.fromDateP.getValue()) < 0 ||                                           /* training program starts before membership */
            DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue()) < MIN_VALIDATION_DAYS ||                /* program validation period lower than minimum */
            DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue()) > Long.valueOf(subscriptionDuration)) { /* program validation period longer than membership */

           this.highlight(this.fromDateP);
            this.highlight(this.toDateP);
            Alert alert = new Alert(AlertType.WARNING, "Il periodo di validità della scheda non specificato o specificato non corretamente.", ButtonType.OK);
            alert.showAndWait();
        } else {
            this.durationLabel.setText(DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue()) + " giorni");
        }
    }

    /**
     * Method to hide from the user the other metric.
     * For example if user selects metric with timer, metric with
     * repetitions with be hidden.
     */
    @FXML
    public void hideOnSelectedMetric() {
        if (this.metricCombo.getValue() != null && this.metricCombo.getValue() == "with timer") {
            this.secondsLabel.setVisible(true);
            this.secondsCombo.setDisable(false);
            this.repetitionLabel.setVisible(false);
            this.repetitionCombo.setDisable(true);
        } else {
            this.secondsLabel.setVisible(false);
            this.secondsCombo.setDisable(true);
            this.repetitionLabel.setVisible(true);
            this.repetitionCombo.setDisable(false);
        }
    }

    /**
     * Method to add to the set of new exercises to the old list.
     * @param exercises to be added
     */
    protected void addExerciesToList(final Set<Exercise> exercises) {
        this.allExercises.addAll(exercises);
    }

    /**
     * Method to remove to the set of new exercises from the old list.
     * @param exercises to be removed
     */
    protected void removeExercises(final Set<Exercise> exercises) {
        this.allExercises.removeAll(exercises);
    }

    /**
     * Method to return the denomination of the selected metric.
     * User to hide the other metric on user selection.
     * @return a string with the metric denomination
     */
    protected String getSelectedMetric() {
        if (this.metricCombo.getValue() != null) {
            return this.metricCombo.getValue();
        } else {
            return "none";
        }
    }

    /**
     * Underline the view component that wasn't completed
     * correctly.
     * @param cont : view component
     */
    public void highlight(final Control cont) {
        cont.setStyle("-fx-border-color: red");
    }

    /**
     * Method to control if the user and training program
     * view fields have been completed correctly.
     * @return true if the fields have been completed correctly
     */
    public boolean areInfoFieldsSelected() {
        boolean tmp = true;
        String error = "Alcuni campi non compilati : \n";

        if (this.fromDateP.getValue() == null) {
            this.highlight(this.fromDateP);
            error += "- data inizio \n";
            tmp = false;
        }
        if (this.toDateP.getValue() == null) {
            this.highlight(this.toDateP);
            error += "- data fine \n";
            tmp = false;
        }
        if (this.goalCombo.getValue() == null) {
            this.highlight(this.goalCombo);
            error += "- goal \n";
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

    /**
     * Method to control if the new exercise
     * view fields have been completed correctly.
     * @return true if the fields have been completed correctly
     */
    public boolean areExerciseFieldsSelected() {
        boolean tmp = true;
        String error = "Alcuni campi non compilati corretamente : \n";

        if (this.exerciseTextField.getText().equals("") || thereIsExercise(getAllExercises(), this.exerciseTextField.getText())) {
            this.highlight(this.exerciseTextField);
            error += " denominazione dell'esercizio \n";
            tmp = false;
        }
        if (this.categoryCombo.getValue() == null) {
            this.highlight(this.categoryCombo);
            error += " categoria \n";
            tmp = false;
        }
        if (this.typeCombo.getValue() == null) {
            this.highlight(this.typeCombo);
            error += " tipo \n";
            tmp = false;
        }
        if (this.metricCombo.getValue() == null) {
            this.highlight(this.metricCombo);
            error += " metrica dell'esecuzione \n";
            tmp = false;
        }
        if (getSelectedMetric().equals("with timer") && this.secondsCombo.getValue() == null) {
            this.highlight(this.secondsCombo);
            error += " timer \n";
            tmp = false;
        }
        if (this.setCombo.getValue() == null) {
            this.highlight(this.setCombo);
            error += " set \n";
            tmp = false;
        }
        if (getSelectedMetric().equals("with repetitions") && this.repetitionCombo.getValue() == null) {
            this.highlight(this.repetitionCombo);
            error += " repitizioni \n";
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

    private boolean thereIsExercise(final List<Exercise> exList, final String name) {
        return exList.stream().anyMatch((ex -> ex.getName().equals(name)));
    }

    /**
     * Return the category from the user
     * category box selection.
     * @param category denomination
     * @return {@link Category}
     */
    protected Category getCategory(final String category) {
        return Arrays.asList(Category.values()).stream().filter(c -> c.toString().equals(category)).findFirst().get();
    }

    /**
     * Return the goal from the user
     * goal box selection.
     * @param goal denomination
     * @return {@link Goal}
     */
    protected Goal getGoal(final String goal) {
        return Arrays.asList(Goal.values()).stream().filter(g -> g.toString().equals(goal)).findFirst().get();
    }

    private void setDefaultStyle() {
        this.categoryCombo.setStyle("");
        this.typeCombo.setStyle("");
        this.metricCombo.setStyle("");
        this.secondsCombo.setStyle("");
        this.setCombo.setStyle("");
        this.repetitionCombo.setStyle("");
    }

    private void resetAllFields() {
        /* Info fields */
        this.goalCombo.setValue(null);
        this.fromDateP.getEditor().clear();
        this.toDateP.getEditor().clear();
        resetExerciseFields();
    }

    /**
     * Clean the exercise view fields.
     */
    protected void resetExerciseFields() {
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

}
