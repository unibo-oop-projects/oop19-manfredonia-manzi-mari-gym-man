package gymman.ui.customers;

import gymman.ui.AbstractPage;

public class AddSubscriptionPage extends AbstractPage {

    public AddSubscriptionPage() {
        super(AddSubscriptionPage.class.getResource("creazioneAbbonamento.fxml"));
    }

    @Override
    public String getId() {
        return "registration_creation";
    }

    @Override
    public String getTitle() {
        return "Create subscription";
    }

    @Override
    public boolean hasMenuEntry() {
        return false;
    }
}
