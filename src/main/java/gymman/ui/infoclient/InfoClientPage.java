package gymman.ui.infoclient;

import gymman.ui.AbstractPage;


// TODO: Auto-generated Javadoc
/**
 * The Class InfoClientPage.
 */
public class InfoClientPage extends AbstractPage {

    /**
     * Instantiates a new info client page.
     */
    public InfoClientPage() {
        super(InfoClientPage.class.getResource("infoclient.fxml"));
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#getId()
     */
    @Override
    public String getId() {
        return "page_InfoClient_Page";
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#getTitle()
     */
    @Override
    public String getTitle() {
        return "Info Cliente";
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#hasMenuEntry()
     */
    @Override
    public boolean hasMenuEntry() {
        return false;
    }
}
