package gymman.ui.infoclient;

import gymman.ui.AbstractPage;

public class LoginClientPage extends AbstractPage {

    public LoginClientPage() {
        super(LoginClientPage.class.getResource("loginUtente.fxml"));
    }

    @Override
    public String getId() {
        return "page_LoginClient_Page";
    }

    @Override
    public String getTitle() {
        return "Login Cliente";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
    }
}
