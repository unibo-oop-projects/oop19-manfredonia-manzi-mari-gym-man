package gymman.ui.tools;

import gymman.ui.AbstractPage;

public class SearchToolPage extends AbstractPage {

    public SearchToolPage() {
        super(ToolsPage.class.getResource("ricercaattrezzi.fxml"));
    }

    @Override
    public String getId() {
        return "SearchTool_Page";
    }

    @Override
    public String getTitle() {
        return "Search Tools";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
    }

}
