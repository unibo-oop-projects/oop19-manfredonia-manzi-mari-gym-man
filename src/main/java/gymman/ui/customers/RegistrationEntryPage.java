package gymman.ui.customers;

import gymman.ui.AbstractPage;

public class RegistrationEntryPage extends AbstractPage {

    public RegistrationEntryPage() {
        super(RegistrationEntryPage.class.getResource("ingressoCliente.fxml"));
    }

    @Override
    public String getId() {
        return "page_registration_entry";
    }

    @Override
    public String getTitle() {
        return "Ingresso";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
    }

}
