package gymman.ui.infoclient;

import gymman.ui.AbstractPage;

/**
 * The Class LoginClientPage.
 */
public class LoginClientPage extends AbstractPage {

    /**
     * Instantiates a new login client page.
     */
    public LoginClientPage() {
        super(LoginClientPage.class.getResource("loginUtente.fxml"));
    }

   /*
    * @see gymman.ui.AbstractPage#getId()
    */
   @Override
    public String getId() {
        return "page_LoginClient_Page";
    }

   /* (non-Javadoc)
    * @see gymman.ui.AbstractPage#getTitle()
    */
   @Override
    public String getTitle() {
        return "Login Cliente";
    }

   /* (non-Javadoc)
    * @see gymman.ui.AbstractPage#hasMenuEntry()
    */
   @Override
    public boolean hasMenuEntry() {
        return true;
    }
}
