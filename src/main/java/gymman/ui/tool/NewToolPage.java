/*
 * 
 */
package gymman.ui.tool;

import gymman.ui.AbstractPage;

// TODO: Auto-generated Javadoc
/**
 * The Class NewToolPage.
 */
public class NewToolPage extends AbstractPage  {

    /**
     * Instantiates a new new tool page.
     */
    public NewToolPage() {
        super(NewToolPage.class.getResource("attrezzi.fxml"));
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#getId()
     */
    @Override
    public String getId() {
        return "page_tool_edit";
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#getTitle()
     */
    @Override
    public String getTitle() {
        return "Crea Attrezzo";
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#hasMenuEntry()
     */
    @Override
    public boolean hasMenuEntry() {
        return false;
    }
}
