package gymman.ui.customers;

import gymman.ui.AbstractPage;

public class SubscriptionPage extends AbstractPage {

    public SubscriptionPage() {
        super(SubscriptionPage.class.getResource("elencoAbbonamenti.fxml"));
    }

    @Override
    public String getId() {
        return "registration_list";
    }

    @Override
    public String getTitle() {
        return "Subscription list";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
    }
}
