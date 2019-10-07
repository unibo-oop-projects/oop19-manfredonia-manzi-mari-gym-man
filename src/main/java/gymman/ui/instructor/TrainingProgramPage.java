package gymman.ui.instructor;

import gymman.ui.AbstractPage;

public class TrainingProgramPage extends AbstractPage{

    public TrainingProgramPage() {
        super(TrainingProgramPage.class.getResource("trainingProgram_form.fxml"));
    }

    @Override
    public String getId() {
        return "page_trainingProgram";

    }

    @Override
    public String getTitle() {
        return "Training Program";
    }

    @Override
    public boolean hasMenuEntry() {
        return false;
    }

}
