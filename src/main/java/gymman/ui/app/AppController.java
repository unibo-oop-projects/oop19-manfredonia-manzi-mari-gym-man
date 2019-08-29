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
    private NavigationService navService;

	@FXML Label pageTitle;
	@FXML VBox sideMenu;
	@FXML Pane content;

	public AppController(NavigationService navService) {
	    this.navService = navService;

	    this.navService.addOnPageChangeHandler(new PageChangeHandler() {

            @Override
            public void handle(Page page) {
                AppController.this.display(page);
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

    private void display(Page page) {
        this.content.getChildren().clear();

        try {
            page.getController().onDisplay();
            this.content.getChildren().add(page.getContent());
        } catch (IOException e) {
            e.printStackTrace();
            Pane errorPane = new StackPane();
            Label errorLabel = new Label("Couldn't load page");
            errorPane.getChildren().add(errorLabel);
            this.content.getChildren().add(errorPane);
        }
    }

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
