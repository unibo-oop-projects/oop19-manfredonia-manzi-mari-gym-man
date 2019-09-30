package gymman.ui.infoclient;

import java.net.URL;

import gymman.ui.AbstractPage;

public class LoginClientPage extends AbstractPage {

    public LoginClientPage(URL fxml) {
        super(LoginClientPage.class.getResource("loginUtente.fxml"));
    }

    @Override
    public String getId() {
        return "page_LoginClient_Page";
    }

    @Override
    public String getTitle() {
        return "Login Client";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
    }
}
