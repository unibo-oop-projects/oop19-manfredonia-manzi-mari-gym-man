package gymman.ui;

public abstract class BasePage implements Page {
    private String id;
    private String title = "";

    public BasePage(String id) {
        this.id = id;
    }

    @Override
    public String getId() {
        return this.id;
    }

    @Override
    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

}
