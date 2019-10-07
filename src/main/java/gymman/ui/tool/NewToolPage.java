package gymman.ui.tool;

import gymman.ui.AbstractPage;

public class NewToolPage extends AbstractPage  {

    public NewToolPage() {
        super(NewToolPage.class.getResource("attrezzi.fxml"));
    }

    @Override
    public String getId() {
        return "page_Tool_Page";
    }

    @Override
    public String getTitle() {
        return "Crea Attrezzo";
    }

    @Override
    public boolean hasMenuEntry() {
        return false;
    }
}
