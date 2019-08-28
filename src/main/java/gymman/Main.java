package gymman;

import gymman.ui.Controller;
import gymman.ui.Page;
import gymman.ui.app.AppController;
import gymman.ui.navigation.NavigationService;
import gymman.ui.navigation.NavigationServiceImpl;
import gymman.ui.roles.RolesController;
import gymman.ui.roles.RolesPage;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;


public class Main extends Application {
	public static final int WINDOW_WIDTH_MIN = 900;
	public static final int WINDOW_HEIGHT_MIN = 600;

	@Override
	public void init() {

	}

	@Override
	public void start(Stage primaryStage) {
		try {
		    NavigationService navService = new NavigationServiceImpl();

		    Page roles = new RolesPage();
		    Controller rolesCtrl = new RolesController();
		    roles.setController(rolesCtrl);

		    navService.registerPage(roles);

			FXMLLoader loader = new FXMLLoader(getClass().getResource("ui/app/App.fxml"));
			AppController appController = new AppController(navService);

			loader.setController(appController);

			Pane root = loader.load();

			Scene scene = new Scene(root, WINDOW_WIDTH_MIN, WINDOW_HEIGHT_MIN);

			primaryStage.setMinWidth(WINDOW_WIDTH_MIN);
			primaryStage.setMinHeight(WINDOW_HEIGHT_MIN);
			primaryStage.setScene(scene);

			appController.onDisplay();
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void stop() {

	}

	public static void main(String[] args) {
		launch(args);
	}
}
