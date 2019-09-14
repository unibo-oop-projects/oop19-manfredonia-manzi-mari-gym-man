package gymman.ui.customers;


import gymman.ui.AbstractPage;

public class AdditionalServicePage extends AbstractPage {

    public AdditionalServicePage() {
        super(AdditionalServicePage.class.getResource("elencoServiziAggiuntivi.fxml"));
    }

    @Override
    public String getId() {
        return "AdditionalService_list";
    }

    @Override
    public String getTitle() {
        return "Additional service list";
    }

    @Override
    public boolean hasMenuEntry() {
        return true;
    }

}
