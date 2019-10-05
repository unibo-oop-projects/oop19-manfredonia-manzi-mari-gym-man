package gymman.ui.tools;

import gymman.ui.AbstractPage;

public class ToolPage extends AbstractPage {

    public ToolPage() {
        super(NewToolsPage.class.getResource("ricercaattrezzi.fxml"));
    }

    @Override
    public String getId() {
        return "page_SearchTool_Page";
    }

    @Override
    public String getTitle() {
        return "Cerca Attrezzo";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
    }

}
