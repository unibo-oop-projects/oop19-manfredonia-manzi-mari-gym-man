package gymman.ui.infoclient;

import gymman.ui.AbstractPage;
import gymman.ui.tools.NewToolsPage;

public class InfoClientPage extends AbstractPage {

    public InfoClientPage() {
        super(NewToolsPage.class.getResource("InfoClienti.fxml"));
    }

    @Override
    public String getId() {
        return "InfoClient_Page";
    }

    @Override
    public String getTitle() {
        return "Info Client";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
    }
}
