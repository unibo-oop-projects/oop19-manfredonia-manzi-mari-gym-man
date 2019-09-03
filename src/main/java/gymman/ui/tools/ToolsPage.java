package gymman.ui.tools;

import gymman.ui.AbstractPage;

public class ToolsPage extends AbstractPage  {
    
    public ToolsPage() {
        super(ToolsPage.class.getResource("attrezzi.fxml"));
    }

    @Override
    public String getId() {
        return "Tool_Page";
    }

    @Override
    public String getTitle() {
        return "Creazione Attrezzi";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
    }
}
