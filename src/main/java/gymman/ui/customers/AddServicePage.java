package gymman.ui.customers;

import gymman.ui.AbstractPage;

public class AddServicePage extends AbstractPage {

    public AddServicePage() {
        super(AddServicePage.class.getResource("creazioneServizioAggiuntivo.fxml"));
    }

    @Override
    public String getId() {
        return "AdditionalService_creation";
    }

    @Override
    public String getTitle() {
        return "Create additional service";
    }

    @Override
    public boolean hasMenuEntry() {
        return false;
    }
}
