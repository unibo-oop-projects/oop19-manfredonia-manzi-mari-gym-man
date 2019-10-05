package gymman.ui.tools;

import gymman.ui.AbstractPage;

public class NewToolsPage extends AbstractPage  {

    public NewToolsPage() {
        super(NewToolsPage.class.getResource("attrezzi.fxml"));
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
