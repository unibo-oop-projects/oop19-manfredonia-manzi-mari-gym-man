package gymman.ui.instructor;

import gymman.ui.AbstractPage;

public class InstructorPage extends AbstractPage {

    public InstructorPage() {
        super(InstructorPage.class.getResource("instructor_form.fxml"));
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
}
