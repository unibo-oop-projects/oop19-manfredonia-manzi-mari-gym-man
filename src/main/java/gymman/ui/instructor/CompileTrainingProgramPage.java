package gymman.ui.instructor;

import gymman.ui.AbstractPage;

public class CompileTrainingProgramPage extends AbstractPage {


    public CompileTrainingProgramPage() {
        super(CompileTrainingProgramPage.class.getResource("compileTrainingProgram.fxml"));
    }

    @Override
    public String getId() {
        return "page_compileTrainingProgram";

    }

    @Override
    public String getTitle() {
        return "Compile new training program";
    }

    @Override
    public boolean hasMenuEntry() {
        return false;
    }
}