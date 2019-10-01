package gymman.ui.customers;

import gymman.ui.AbstractPage;

public class AddRegistrationPage extends AbstractPage {

    public AddRegistrationPage() {
        super(AddRegistrationPage.class.getResource("creazioneIscrizione.fxml"));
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
        return false;
    }
}
