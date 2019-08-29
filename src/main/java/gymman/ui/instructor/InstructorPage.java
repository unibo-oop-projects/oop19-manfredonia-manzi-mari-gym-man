package gymman.ui.instructor;

import java.io.IOException;
import java.util.Optional;

import gymman.ui.Controller;
import gymman.ui.Page;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.Pane;

public class InstructorPage implements Page {
    private FXMLLoader loader;
    private Optional<Pane> root = Optional.empty();

    public InstructorPage() {
        this.loader = new FXMLLoader(getClass().getResource("instructor_form.fxml"));
    }

    @Override
    public String getId() {
        return "instructor";
    }

    @Override
    public String getTitle() {
        return "Instructor";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
    }

    @Override
    public void setController(Controller controller) {
        this.loader.setController(controller);
    }

    @Override
    public Controller getController() {
        return this.loader.getController();
    }

    @Override
    public Pane getContent() throws IOException {
        if (!this.root.isPresent()) {
            this.root = Optional.of(this.loader.load());
        }
        return this.root.get();
    }

}
