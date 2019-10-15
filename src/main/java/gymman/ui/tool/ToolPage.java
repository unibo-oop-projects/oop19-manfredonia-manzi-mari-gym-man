/*
 * 
 */
package gymman.ui.tool;

import gymman.ui.AbstractPage;

// TODO: Auto-generated Javadoc
/**
 * The Class ToolPage.
 */
public class ToolPage extends AbstractPage {

    /**
     * Instantiates a new tool page.
     */
    public ToolPage() {
        super(NewToolPage.class.getResource("ricercaattrezzi.fxml"));
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#getId()
     */
    @Override
    public String getId() {
        return "page_SearchTool_Page";
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#getTitle()
     */
    @Override
    public String getTitle() {
        return "Cerca Attrezzo";
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#hasMenuEntry()
     */
    @Override
    public boolean hasMenuEntry() {
        return true;
    }

}
