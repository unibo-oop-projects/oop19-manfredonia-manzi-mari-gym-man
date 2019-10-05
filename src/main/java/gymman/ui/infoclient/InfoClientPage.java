package gymman.ui.infoclient;

import gymman.ui.AbstractPage;

public class InfoClientPage extends AbstractPage {

    public InfoClientPage() {
        super(InfoClientPage.class.getResource("infoclient.fxml"));
    }

    @Override
    public String getId() {
        return "page_InfoClient_Page";
    }

    @Override
    public String getTitle() {
        return "Info Cliente";
    }

    @Override
    public boolean hasMenuEntry() {
        return false;
    }
}
