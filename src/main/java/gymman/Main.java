package gymman;

import gymman.auth.AuthService;
import gymman.auth.AuthServiceImpl;
import gymman.auth.RoleRepository;
import gymman.auth.RoleRepositoryImpl;
import gymman.auth.UserRepository;
import gymman.auth.UserRepositoryImpl;
import gymman.customers.CustomerRepository;
import gymman.customers.CustomerRepositoryImpl;
import gymman.customers.RegistrationRepository;
import gymman.customers.RegistrationRepositoryImpl;
import gymman.customers.SubscriptionTypeRepository;
import gymman.customers.SubscriptionTypeRepositoryImpl;
import gymman.ui.Controller;
import gymman.ui.Page;
import gymman.ui.app.AppController;
import gymman.ui.customers.AddSubscriptionPage;
import gymman.ui.customers.CreateRegistrationController;
import gymman.ui.customers.CreateSubscriptionController;
import gymman.ui.customers.RegistrationPage;
import gymman.ui.customers.SubscriptionController;
import gymman.ui.customers.SubscriptionPage;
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
		    // Repositories
		    UserRepository userRepo = new UserRepositoryImpl();
		    RoleRepository roleRepo = new RoleRepositoryImpl();
		    CustomerRepository customerRepo = new CustomerRepositoryImpl();
		    RegistrationRepository registrationRepo = new RegistrationRepositoryImpl();
		    SubscriptionTypeRepository subscriptionTypeRepo = new SubscriptionTypeRepositoryImpl();

		    // Services
		    NavigationService navService = new NavigationServiceImpl();
		    AuthService authService = new AuthServiceImpl(userRepo, roleRepo);

		    // Roles
		    Page roles = new RolesPage();
		    Controller rolesCtrl = new RolesController();
		    roles.setController(rolesCtrl);
		    navService.registerPage(roles);

		    // Registration
		    Page registration = new RegistrationPage();
		    Controller registrationCtrl = new CreateRegistrationController(customerRepo, subscriptionTypeRepo, registrationRepo);
		    registration.setController(registrationCtrl);
		    navService.registerPage(registration);

		    // Subscription
		    Page subscription = new SubscriptionPage();
		    Controller subscriptionCtrl = new SubscriptionController(customerRepo, subscriptionTypeRepo, registrationRepo);
		    subscription.setController(subscriptionCtrl);
		    navService.registerPage(subscription);

		    // New Subscription
		    Page addSubscription = new AddSubscriptionPage();
		    Controller createSubscriptionCtrl = new CreateSubscriptionController(customerRepo, subscriptionTypeRepo, registrationRepo);
		    addSubscription.setController(createSubscriptionCtrl);
		    navService.registerPage(addSubscription);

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
