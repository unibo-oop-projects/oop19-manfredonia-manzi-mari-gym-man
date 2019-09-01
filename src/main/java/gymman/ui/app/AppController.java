package gymman.ui.app;

import java.io.IOException;

import gymman.ui.Controller;
import gymman.ui.Page;
import gymman.ui.navigation.NavigationService;
import gymman.ui.navigation.PageChangeHandler;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AppController implements Controller {
    private final NavigationService navService;

	@FXML private Label pageTitle;
	@FXML private VBox sideMenu;
	@FXML private Pane content;

	public AppController(final NavigationService navService) {
	    this.navService = navService;

	    this.navService.addOnPageChangeHandler(new PageChangeHandler() {

            @Override
            public void handle(final Page page) {
                AppController.this.display(page); // NOPMD by mattia on 29/08/19 9.21
            }

	    });
	}

	public void initialize() {
        this.pageTitle.setText("Dashboard");
        this.populateMenu();
	}

    @Override
    public void onInit() {

    }

    @Override
    public void onDisplay() {

    }

    private void display(final Page page) {
        this.content.getChildren().clear();
        this.pageTitle.setText(page.getTitle());

        try {
            page.getController().onDisplay(); // NOPMD by mattia on 29/08/19 9.22
            this.content.getChildren().add(page.getContent());
        } catch (IOException e) {
            e.printStackTrace();
            final Pane errorPane = new StackPane();
            final Label errorLabel = new Label("Couldn't load page");
            errorPane.getChildren().add(errorLabel); // NOPMD by mattia on 29/08/19 9.24
            this.content.getChildren().add(errorPane);
        }
    }

    private void populateMenu() {
        this.navService.getPages().stream()
            .filter(p -> p.hasMenuEntry())
            .sorted((a, b) -> a.getTitle().compareTo(b.getTitle()))
            .map(p -> this.createMenuButton(p))
            .forEach(btn -> this.sideMenu.getChildren().add(btn));
    }

    private Button createMenuButton(Page page) {
        Button btn = new Button(page.getTitle());
        btn.getStyleClass().add("menu-button");
        btn.setOnAction(event -> this.navService.navigate(page));
        return btn;
    }
}
