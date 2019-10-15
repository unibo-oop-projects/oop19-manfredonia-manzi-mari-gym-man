package gymman.ui.infoclient;

import gymman.ui.AbstractPage;

// TODO: Auto-generated Javadoc
/**
 * The Class BMIPage.
 */
public class BMIPage extends AbstractPage {

    /**
     * Instantiates a new BMI page.
     */
    public BMIPage() {
        super(BMIPage.class.getResource("BMI.fxml"));
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#getId()
     */
    @Override
    public String getId() {
        return "page_BMI_Page";
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#getTitle()
     */
    @Override
    public String getTitle() {
        return "BMI Cliente";
    }

    /* (non-Javadoc)
     * @see gymman.ui.AbstractPage#hasMenuEntry()
     */
    @Override
    public boolean hasMenuEntry() {
        return false;
    }
}
