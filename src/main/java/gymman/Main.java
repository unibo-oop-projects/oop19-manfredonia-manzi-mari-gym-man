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
import gymman.ui.instructor.InstructorController;
import gymman.ui.instructor.InstructorPage;
import gymman.ui.instructor.TrainingProgramController;
import gymman.ui.instructor.TrainingProgramPage;
import gymman.ui.navigation.NavigationService;
import gymman.ui.navigation.NavigationServiceImpl;
import gymman.ui.roles.NewRoleController;
import gymman.ui.roles.NewRolePage;
import gymman.ui.roles.RolesController;
import gymman.ui.roles.RolesPage;
import gymman.ui.tools.ToolsController;
import gymman.ui.tools.ToolsPage;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;


public class Main extends Application {
	public static final int WINDOW_WIDTH_MIN = 1100;
	public static final int WINDOW_HEIGHT_MIN = 600;

	@Override
	public void init() {

	}

	@Override
	public void start(Stage primaryStage) {
		try {
		    // Repositories
		    final UserRepository userRepo = new UserRepositoryImpl();
		    final RoleRepository roleRepo = new RoleRepositoryImpl();
		    final CustomerRepository customerRepo = new CustomerRepositoryImpl();
		    final RegistrationRepository registrationRepo = new RegistrationRepositoryImpl();
		    final SubscriptionTypeRepository subscriptionTypeRepo = new SubscriptionTypeRepositoryImpl();

		    // Services
		    final NavigationService navService = new NavigationServiceImpl();
			final AuthService authService = new AuthServiceImpl(userRepo, roleRepo);

			// Roles
		    final Page roles = new RolesPage();
		    final Controller rolesCtrl = new RolesController(roleRepo, navService, authService);
		    roles.setController(rolesCtrl);
			navService.registerPage(roles);

			// New Role
			final Page newRole = new NewRolePage();
			final Controller newRoleCtrl = new NewRoleController(authService, roleRepo, navService);
			newRole.setController(newRoleCtrl);
			navService.registerPage(newRole);

		    // Registration
		    final Page registration = new RegistrationPage();
		    final Controller registrationCtrl = new CreateRegistrationController(customerRepo, subscriptionTypeRepo, registrationRepo);
		    registration.setController(registrationCtrl);
		    navService.registerPage(registration);

		    // Subscription
		    final Page subscription = new SubscriptionPage();
		    final Controller subscriptionCtrl = new SubscriptionController(customerRepo, subscriptionTypeRepo, registrationRepo);
		    subscription.setController(subscriptionCtrl);
		    navService.registerPage(subscription);

		    // New Subscription
		    final Page addSubscription = new AddSubscriptionPage();
		    final Controller createSubscriptionCtrl = new CreateSubscriptionController(customerRepo, subscriptionTypeRepo, registrationRepo);
		    addSubscription.setController(createSubscriptionCtrl);
		    navService.registerPage(addSubscription);

		    // Instructor form
		    final Page instructor = new InstructorPage();
		    final Controller instructorCtrl = new InstructorController(navService);
		    instructor.setController(instructorCtrl);
			navService.registerPage(instructor);

	         // TrainingProgram form
            final Page trainingProgram = new TrainingProgramPage();
            final Controller trainingProgramCtrl = new TrainingProgramController();
            trainingProgram.setController(trainingProgramCtrl);
            navService.registerPage(trainingProgram);

			// Tools
			final Page tools = new ToolsPage();
			final Controller toolsCtrl = new ToolsController(navService, authService);
			tools.setController(toolsCtrl);
			navService.registerPage(tools);

			final FXMLLoader loader = new FXMLLoader(getClass().getResource("ui/app/App.fxml"));
			final AppController appController = new AppController(navService);

			loader.setController(appController);

			final Pane root = loader.load();

			final Scene scene = new Scene(root, WINDOW_WIDTH_MIN, WINDOW_HEIGHT_MIN);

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
