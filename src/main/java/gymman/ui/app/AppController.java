package gymman.ui.app;

import java.io.IOException;

import gymman.ui.Controller;
import gymman.ui.Page;
import gymman.ui.navigation.NavigationService;
import gymman.ui.navigation.PageChangeHandler;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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

    @SuppressWarnings("PMD")
    private void populateMenu() {
        for (Page page : this.navService.getPages()) {
            if (!page.hasMenuEntry()) {
                continue;
            }

            Button btn = new Button(page.getTitle());
            btn.getStyleClass().add("menu-button");

            btn.setOnAction(new EventHandler<ActionEvent>() {

                @Override
                public void handle(ActionEvent event) {
                    AppController.this.navService.navigate(page);
                }

            });

            this.sideMenu.getChildren().add(btn);
        }
    }


}
