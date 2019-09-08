package gymman.ui.app;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import gymman.ui.Controller;
import gymman.ui.Page;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class AppController implements Controller {
    private static final Logger logger = LogManager.getLogger("gymman");

    private final NavigationService navService;

	@FXML private Label pageTitle;
	@FXML private VBox sideMenu;
	@FXML private Pane content;

	public AppController(final NavigationService navService) {
	    this.navService = navService;
        this.navService.addOnPageChangeHandler(page -> this.display(page));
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
        logger.info("Displaying page {}", page.getId());

        this.content.getChildren().clear();
        this.pageTitle.setText(page.getTitle());

        try {
            this.content.getChildren().add(page.getContent());
            page.getController().onDisplay(); // NOPMD by mattia on 29/08/19 9.22
        } catch (IOException e) {
            logger.catching(e);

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

    @FXML
    public void onBackClicked() {
        this.navService.back();
    }
}
