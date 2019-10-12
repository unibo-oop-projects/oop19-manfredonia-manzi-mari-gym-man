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

public abstract class AbstractModifyProgramController implements Controller {

    protected final NavigationService nav;
    protected final TrainingProgramPlanRepository trainingProgramRepo;

    private final static int MIN_VALIDATION_DAYS = 1;
    private static int subscriptionDuration = 0;

    @Getter @Setter private LocalDate sinceDate;
    @Getter @Setter private Customer customer;
    @Getter private List<Exercise> allExercises = new ArrayList<>();

    private static ObservableList<String> seconds = FXCollections.observableArrayList(Arrays.asList("30","60", "90", "120", "150", "180", "210"));
    private static ObservableList<String> sets = FXCollections.observableArrayList(Arrays.asList("1", "2", "3", "4", "5", "6", "7", "8", "9", "10"));
    private static ObservableList<String> repetitions =  FXCollections.observableArrayList(Arrays.asList( "3", "5", "8", "10", "12", "15"));

    @FXML protected ComboBox<String> goalCombo, categoryCombo, typeCombo, metricCombo, secondsCombo, setCombo, repetitionCombo;
    @FXML protected Label nameLabel, contactLabel, typeLabel, instructorLabel, durationLabel, secondsLabel, repetitionLabel, exSizeLabel;
    @FXML protected TextField exerciseTextField;
    @FXML protected DatePicker fromDateP, toDateP;


    public AbstractModifyProgramController(NavigationService nav, TrainingProgramPlanRepository trainingProgramRepo) {
        this.nav = nav;
        this.trainingProgramRepo = trainingProgramRepo;
    }

    @Override
    public void onDisplay() {
        updateView();
    }


    protected void updateView() {
        this.setCustomer(Customer.class.cast(this.nav.getNavParams().getWithoutRemoving("customer")));

        sinceDate = LocalDate.class.cast(this.nav.getNavParams().getWithoutRemoving("sinceDate"));
        subscriptionDuration = Integer.class.cast(this.nav.getNavParams().getWithoutRemoving("duration"));

        String type = String.class.cast(this.nav.getNavParams().getWithoutRemoving("type"));
        LocalDate toDate = DateUtils.addDays(sinceDate, subscriptionDuration);

        //sendDataToControllers(this.getCustomer(), type, subscriptionDuration, sinceDate);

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

    @FXML
    public void addExercise() {
        setDefaultStyle();
        if (!areExerciseFieldsSelected()) {

        } else {
            final Metric exerciseMetric;
            if(getSelectedMetric().equals("with timer")) {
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

    @FXML
    public void backToInstructorPage() {
        resetAllFields();
        this.nav.navigate("instructor");
    }

    @FXML
    public void isPeriodValidationCorrect() {
       if (this.fromDateP.getValue()==null || this.toDateP.getValue()==null ||                                                       /* no dates selected */
            DateUtils.daysBetweenLocalDates(getSinceDate(), this.fromDateP.getValue())<0 ||                                          /* training program starts before membership */
            DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue())< MIN_VALIDATION_DAYS ||              /* program validation period lower than minimum */
            DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue())> Long.valueOf(subscriptionDuration)) /* program validation period longer than membership */
       {
           this.highlight(this.fromDateP);
            this.highlight(this.toDateP);
            Alert alert = new Alert(AlertType.WARNING, "Il periodo di validità della scheda non specificato o specificato non corretamente.", ButtonType.OK);
            alert.showAndWait();
        }else {
            this.durationLabel.setText(DateUtils.daysBetweenLocalDates(this.fromDateP.getValue(), this.toDateP.getValue()) + " giorni");
        }
    }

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

    protected void addExerciesToList(Set<Exercise> exList) {
        this.allExercises.addAll(exList);
    }

    protected void removeExercises(Set<Exercise> exList) {
        this.allExercises.removeAll(exList);
    }

    protected String getSelectedMetric() {
        if(this.metricCombo.getValue()!=null) {
            return this.metricCombo.getValue();
        }else {
            return "none";
        }
    }

    public void highlight(Control cont) {
        cont.setStyle("-fx-border-color: red");
    }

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
        if ( getSelectedMetric().equals("with timer") && this.secondsCombo.getValue() == null) {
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

    private boolean thereIsExercise(List<Exercise> exList, String name) {
        return exList.stream().anyMatch((ex -> ex.getName().equals(name)));
    }

    protected Category getCategory(String category) {
        return Arrays.asList(Category.values()).stream().filter((c)-> c.toString().equals(category)).findFirst().get();
    }

    protected Goal getGoal(String goal) {
        return Arrays.asList(Goal.values()).stream().filter((g)-> g.toString().equals(goal)).findFirst().get();
    }

   /* private void sendDataToControllers(Customer customer, String type, Integer duration, LocalDate sinceDate) {
        this.nav.getNavParams().set("customer", customer);
        this.nav.getNavParams().set("type", type);
        this.nav.getNavParams().set("sinceDate", sinceDate);
        this.nav.getNavParams().set("duration", duration);

    } */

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
