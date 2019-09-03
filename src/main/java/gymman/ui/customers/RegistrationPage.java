package gymman.ui.customers;

import gymman.ui.AbstractPage;

public class RegistrationPage extends AbstractPage {

    public RegistrationPage() {
        super(RegistrationPage.class.getResource("creazioneIscrizione.fxml"));
    }

    @Override
    public String getId() {
        return "registration_creation";
    }

    @Override
    public String getTitle() {
        return "Create registration";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
    }
}
