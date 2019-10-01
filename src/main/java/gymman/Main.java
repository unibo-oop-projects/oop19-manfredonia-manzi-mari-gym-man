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
import gymman.employees.EmployeeRepository;
import gymman.employees.EmployeeRepositoryImpl;
import gymman.fitness.Category;
import gymman.fitness.ExecutionMetric;
import gymman.fitness.Exercise;
import gymman.fitness.Goal;
import gymman.fitness.TrainingProgramPlanRepository;
import gymman.fitness.TrainingProgramPlanRepositoryImpl;
import gymman.tools.ToolsRepositoryImpl;
import gymman.ui.Controller;
import gymman.ui.Page;
import gymman.ui.app.AppController;
import gymman.ui.customers.AddCustomerPage;
import gymman.ui.customers.AddSubscriptionPage;
import gymman.ui.customers.CreateCustomerController;
import gymman.ui.customers.CreateRegistrationController;
import gymman.ui.customers.CreateSubscriptionController;
import gymman.ui.customers.CustomerController;
import gymman.ui.customers.CustomerPage;
import gymman.ui.customers.RegistrationPage;
import gymman.ui.customers.SubscriptionController;
import gymman.ui.customers.SubscriptionPage;
import gymman.ui.employees.EditEmployeeController;
import gymman.ui.employees.EditEmployeePage;
import gymman.ui.employees.EmployeesController;
import gymman.ui.employees.EmployeesPage;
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
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;


public class Main extends Application {
	public static final int WINDOW_WIDTH_MIN = 1200;
	public static final int WINDOW_HEIGHT_MIN = 800;

	@Override
	public void init() {

	}

	@Override
	public void start(Stage primaryStage) {
		try {
		    // Repositories
		    final UserRepository userRepo = new UserRepositoryImpl();
			final RoleRepository roleRepo = new RoleRepositoryImpl();
			final EmployeeRepository employeeRepo = new EmployeeRepositoryImpl();
		    final CustomerRepository customerRepo = new CustomerRepositoryImpl();
		    final RegistrationRepository registrationRepo = new RegistrationRepositoryImpl();
		    final SubscriptionTypeRepository subscriptionTypeRepo = new SubscriptionTypeRepositoryImpl();
		    final ToolRepository toolsrepository = new ToolsRepositoryImpl();
		    final AdditionalServiceRepository serviceRepo = new AdditionalServiceRepositoryImpl();
		    final TrainingProgramPlanRepository trainingProgramRepo = new TrainingProgramPlanRepositoryImpl();



			// Test data
			// TODO move to external file
		    Customer custDemo = new  CustomerImpl("cokle","sokol", "guri", "grusokww043", LocalDate.of(1998, 07, 10), "cokle@gmail.com", "0687245");
		    customerRepo.add(custDemo);
		    customerRepo.add(new CustomerImpl("dado","daniele", "manfredonia", "fakd5k3lf", LocalDate.of(1998, 07, 10), "dado@gmail.com", "333333333333"));
	        customerRepo.add(new CustomerImpl("anto","antonio", "manfredonia", "fksoppoerwp", LocalDate.of(1997, 02, 25), "anto@gmail.com", "3452195521"));
	        customerRepo.add(new CustomerImpl("manz","matteo", "manzi", "mnbhdjka34sk",LocalDate.of(1996, 04, 18), "manz@gmail.com", "3469029484"));
	        customerRepo.add(new CustomerImpl("matti","mattia", "mari", "mngkdj3j5", LocalDate.of(1996, 05, 20), "mat@gmail.com", "345667809"));
	        customerRepo.add(new CustomerImpl("jakova","gjulio", "paulo", "fakdwad5k3lf", LocalDate.of(1998, 07, 22), "gjulio@gmail.com", "3807975519"));
            customerRepo.add(new CustomerImpl("presti","danilo", "vigo", "dani123dkw", LocalDate.of(1995, 06, 8), "danilo@gmail.com", "338705795"));
            customerRepo.add(new CustomerImpl("lelli","marko", "terni", "marfko21da", LocalDate.of(1976, 11, 22), "marko@gmail.com", "87953205"));


	        subscriptionTypeRepo.add(new SubscriptionTypeImpl("crossfit", "fai un percorso",10.0));
	        subscriptionTypeRepo.add(new SubscriptionTypeImpl("zumba", "salta",08.0));
	        subscriptionTypeRepo.add(new SubscriptionTypeImpl("pesi", "tira su",15.0));
	        registrationRepo.add(new RegistrationImpl("cokle", "adv", subscriptionTypeRepo.getByName("crossfit").get(), LocalDate.now(), 6, 10));
	        registrationRepo.add(new RegistrationImpl("dado", "adv", subscriptionTypeRepo.getByName("crossfit").get(), LocalDate.now(), 6, 10));
	        registrationRepo.add(new RegistrationImpl("anto", "fjafjs", subscriptionTypeRepo.getByName("crossfit").get(), LocalDate.now(), 3, 30));
	        registrationRepo.add(new RegistrationImpl("manz", "sgs", subscriptionTypeRepo.getByName("zumba").get(), LocalDate.now(), 2, 0));
	        registrationRepo.add(new RegistrationImpl("matti", "gsfw", subscriptionTypeRepo.getByName("zumba").get(), LocalDate.now(), 12, 20));
            registrationRepo.add(new RegistrationImpl("jakova", "dwa", subscriptionTypeRepo.getByName("crossfit").get(), LocalDate.now(), 12, 20));
            registrationRepo.add(new RegistrationImpl("presti", "ddfw", subscriptionTypeRepo.getByName("zumba").get(), LocalDate.now(), 12, 20));
            registrationRepo.add(new RegistrationImpl("lelli", "dwa", subscriptionTypeRepo.getByName("crossfit").get(), LocalDate.now(), 12, 20));

            Exercise ex1 = new Exercise.ExerciseBuilder().name("Ex 1 ")
                    .executionMetric(ExecutionMetric.withTimer(10))
                    .category(Category.FULL_BODY)
                    .buildExercise();

            trainingProgramRepo.add(new TrainingProgram.TrainingProgramBuilder()
                                     .customer(custDemo)
                                     .goal(Goal.BUILD_MUSCLE)
                                     .periodValidationFrom(parseDate("2019-04-04"))
                                     .periodValidationTo(parseDate("2019-05-05"))
                                     .addNewExercise(ex1)
                                     .addNewExercise(new Exercise.ExerciseBuilder().name("Ex 2 ")
                                             .executionMetric(ExecutionMetric.withSetsAndRepetitions(10, 10))
                                             .category(Category.FULL_BODY)
                                             .buildExercise())
                                     .buildTrainingProgramPlan());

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

			// Employees
			final Page employees = new EmployeesPage();
			final Controller employeesCtrl = new EmployeesController(employeeRepo, navService, authService);
			employees.setController(employeesCtrl);
			navService.registerPage(employees);

			// Edit employee
			final Page editEmployee = new EditEmployeePage();
			final Controller editEmployeeCtrl = new EditEmployeeController(authService, employeeRepo, navService);
			editEmployee.setController(editEmployeeCtrl);
			navService.registerPage(editEmployee);

		    //Customer
		    final Page customer = new CustomerPage();
            final Controller customerCtrl = new CustomerController(customerRepo, subscriptionTypeRepo, registrationRepo, navService);
            customer.setController(customerCtrl);
            navService.registerPage(customer);

            // New Customer
            final Page addCustomer = new AddCustomerPage();
            final Controller createCustomerCtrl = new CreateCustomerController(customerRepo, subscriptionTypeRepo, registrationRepo, navService);
            addCustomer.setController(createCustomerCtrl);
            navService.registerPage(addCustomer);

            // Registration
            final Page registration = new RegistrationPage();
            final Controller registrationCtrl = new RegistrationController(customerRepo, subscriptionTypeRepo, registrationRepo, navService);
            registration.setController(registrationCtrl);
            navService.registerPage(registration);

		    // New Registration
		    final Page addRegistration = new AddRegistrationPage();
		    final Controller createRegistrationCtrl = new CreateRegistrationController(customerRepo, subscriptionTypeRepo, registrationRepo,serviceRepo, navService);
		    addRegistration.setController(createRegistrationCtrl);
		    navService.registerPage(addRegistration);

		    // Subscription
		    final Page subscription = new SubscriptionPage();
		    final Controller subscriptionCtrl = new SubscriptionController(customerRepo, subscriptionTypeRepo, registrationRepo, navService);
		    subscription.setController(subscriptionCtrl);
		    navService.registerPage(subscription);

		    // New Subscription
		    final Page addSubscription = new AddSubscriptionPage();
		    final Controller createSubscriptionCtrl = new CreateSubscriptionController(customerRepo, subscriptionTypeRepo, registrationRepo, navService);
		    addSubscription.setController(createSubscriptionCtrl);
		    navService.registerPage(addSubscription);

		    // AdditionalService
		    final Page additionalService = new AdditionalServicePage();
            final Controller addServiceCtrl = new ServiceController(serviceRepo, navService);
            additionalService.setController(addServiceCtrl);
            navService.registerPage(additionalService);

		    // New AdditionalService
            final Page addService = new AddServicePage();
            final Controller createServiceCtrl = new CreateServiceController(serviceRepo, navService);
            addService.setController(createServiceCtrl);
            navService.registerPage(addService);

		    // Instructor form
		    final Page instructor = new InstructorPage();
		    final Controller instructorCtrl = new InstructorController(navService, customerRepo, registrationRepo);
		    instructor.setController(instructorCtrl);
			navService.registerPage(instructor);

	         // TrainingProgram form
            final Page trainingProgram = new TrainingProgramPage();
            final Controller trainingProgramCtrl = new TrainingProgramController(navService, trainingProgramRepo);
            trainingProgram.setController(trainingProgramCtrl);
            navService.registerPage(trainingProgram);

			// Tools
			final Page tools = new NewToolsPage();
			final Controller toolsCtrl = new NewToolsController(toolsrepository, navService, authService);
			tools.setController(toolsCtrl);
			navService.registerPage(tools);

			// SearchTools
	        final Page searchtools = new ToolPage();
            final Controller searchtoolCtrl = new ToolController(toolsrepository, navService, authService);
            searchtools.setController(searchtoolCtrl);
			navService.registerPage(searchtools);

			// InfoClient
			final Page infoclient = new InfoClientPage();
			final Controller infoclientCtrl = new InfoClientController(customerRepo, navService, authService);
			infoclient.setController(infoclientCtrl);
			navService.registerPage(infoclient);

			// InfoClient
            final Page loginClient = new LoginClientPage();
            final Controller loginClientCtrl = new LoginClientController(customerRepo, navService, authService);
            loginClient.setController(loginClientCtrl);
            navService.registerPage(loginClient);

			final FXMLLoader loader = new FXMLLoader(getClass().getResource("ui/app/App.fxml"));
			final AppController appController = new AppController(navService);

			loader.setController(appController);

			final Pane root = loader.load();

			final Scene scene = new Scene(root, WINDOW_WIDTH_MIN, WINDOW_HEIGHT_MIN);

			primaryStage.setMinWidth(WINDOW_WIDTH_MIN);
			primaryStage.setMinHeight(WINDOW_HEIGHT_MIN);
			primaryStage.setScene(scene);

			primaryStage.show();
			appController.onDisplay();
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
