package gymman.ui.customers;

import gymman.ui.AbstractPage;

// TODO: Auto-generated Javadoc
/**
 * The Class AddSubscriptionPage.
 */
public class AddSubscriptionPage extends AbstractPage {

    /**
     * Instantiates a new adds the subscription page.
     */
    public AddSubscriptionPage() {
        super(AddSubscriptionPage.class.getResource("creazioneAbbonamento.fxml"));
    }

    /**
     * Gets the id.
     *
     * @return the id
     */
    @Override
    public String getId() {
        return "page_subscription_creation";
    }

    /**
     * Gets the title.
     *
     * @return the title
     */
    @Override
    public String getTitle() {
        return "Create subscription";
    }

    /**
     * Checks for menu entry.
     *
     * @return true, if successful
     */
    @Override
    public boolean hasMenuEntry() {
        return false;
    }
}
