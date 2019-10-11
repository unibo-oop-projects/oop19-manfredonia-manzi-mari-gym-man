package gymman.ui.instructor;

import gymman.ui.AbstractPage;

/**
 *
 * Class used to create the page to edit an existing {@link TrainingProgram}.
 *
 */

public class EditTrainingProgramPage extends AbstractPage {

    public EditTrainingProgramPage() {
        super(EditTrainingProgramPage.class.getResource("editTrainingProgram.fxml"));
    }

    @Override
    public String getId() {
        return "editTrainingProgram";
    }

    @Override
    public String getTitle() {
        return "Edit Training Program";
    }

    @Override
    public boolean hasMenuEntry() {
        return false;
    }
}

