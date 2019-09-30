package gymman.ui.instructor;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import gymman.fitness.Category;
import gymman.fitness.ExecutionMetric;
import gymman.fitness.Exercise;
import gymman.ui.Controller;
import javafx.fxml.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;

public class ExerciseController  implements Controller{

    @FXML
    private AnchorPane exerciseCard;

    @FXML
    private Label nameLabel, categoryLabel, typeLabel, metricLabel;

    @FXML
    private ImageView exerciseImage;

    private final static String imagePath = "";
    private final Exercise e1 = new Exercise.ExerciseBuilder().name("Ex 1 ")
            .executionMetric(ExecutionMetric.withTimer(10)).category(Category.FULL_BODY)
            .buildExercise();




    public AnchorPane loadExercises(Exercise exercise) {
        try {
            this.exerciseCard = (AnchorPane) FXMLLoader.load(
                    ExerciseController.class.getResource("exercise_container.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        initialiseExercisePane(getContainerNodes(this.exerciseCard));
        uploadDataToExercisePane(exercise);

        return exerciseCard;
    }


    @Override
    public void onDisplay() {
    }


    private void initialiseExercisePane(Map<String, Node> nodesMap) {
        this.exerciseImage = (ImageView) nodesMap.entrySet().stream().filter(node -> node.getKey().equals("exerciseImage")).map(Map.Entry::getValue).findFirst().orElse(null);
        this.nameLabel = (Label) nodesMap.entrySet().stream().filter(node -> node.getKey().equals("nameLabel")).map(Map.Entry::getValue).findFirst().orElse(null);
        this.categoryLabel = (Label) nodesMap.entrySet().stream().filter(node -> node.getKey().equals("categoryLabel")).map(Map.Entry::getValue).findFirst().orElse(null);
        this.typeLabel = (Label) nodesMap.entrySet().stream().filter(node -> node.getKey().equals("typeLabel")).map(Map.Entry::getValue).findFirst().orElse(null);
        this.metricLabel = (Label) nodesMap.entrySet().stream().filter(node -> node.getKey().equals("metricLabel")).map(Map.Entry::getValue).findFirst().orElse(null);
    }


    private Map<String, Node> getContainerNodes(Pane container) {
        Map<String, Node> components = new HashMap<>();

        container.getChildren().forEach((component) -> {
            if (component.getId() != null) {
                System.out.println("Entered If " + component.getId());
                components.put(component.getId(), component);
            }
        });
        return components;
    }


    private void uploadDataToExercisePane(Exercise ex) {
        this.nameLabel.setText(ex.getName());
        this.categoryLabel.setText(ex.getCategory().toString());
        this.typeLabel.setText(ex.getCategory().getType().toString());
        this.metricLabel.setText(ex.getExecutionMetric().toString());
    }

}
