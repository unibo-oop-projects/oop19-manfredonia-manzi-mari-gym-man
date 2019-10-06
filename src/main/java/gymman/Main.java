package gymman;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import gymman.auth.*;
import gymman.customers.*;
import gymman.employees.*;
import gymman.fitness.*;
import gymman.infoclient.*;
import gymman.tools.*;
import gymman.ui.*;
import gymman.ui.app.*;
import gymman.ui.customers.*;
import gymman.ui.employees.*;
import gymman.ui.infoclient.*;
import gymman.ui.instructor.*;
import gymman.ui.navigation.*;
import gymman.ui.roles.*;
import gymman.ui.tools.*;
import javafx.application.*;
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
		    final BmiRepository bmirepo = new BmiRepositoryImpl();


			// Test data
			// TODO move to external file
		    Customer custDemo = Customer.of("123", "sokol", "guri",  LocalDate.of(1998, 07, 10), "grusokww043", "cokle@gmail.com", "0687245", "cokle");
		    customerRepo.add(custDemo);
		    customerRepo.add(Customer.of("456", "daniele", "manfredonia",  LocalDate.of(1998, 07, 10), "fakd5k3lf","dado@gmail.com", "333333333333", "dado"));
	        customerRepo.add(Customer.of("789", "antonio", "manfredonia",  LocalDate.of(1997, 02, 25), "fksoppoerwp", "anto@gmail.com", "3452195521", "anto"));
	        customerRepo.add(Customer.of("147","matteo", "manzi", LocalDate.of(1996, 04, 18), "mnbhdjka34sk", "manz@gmail.com", "3469029484", "manz"));
	        customerRepo.add(Customer.of("258","mattia", "mari",  LocalDate.of(1996, 05, 20), "mngkdj3j5", "mat@gmail.com", "345667809", "matti"));
	        customerRepo.add(Customer.of("369","gjulio", "paulo",  LocalDate.of(1998, 07, 22), "fakdwad5k3lf", "gjulio@gmail.com", "3807975519", "jakova"));
            customerRepo.add(Customer.of("951","danilo", "vigo",  LocalDate.of(1995, 06, 8), "dani123dkw", "danilo@gmail.com", "338705795", "presti"));
            customerRepo.add(Customer.of("159","marko", "terni",  LocalDate.of(1976, 11, 22), "marfko21da", "marko@gmail.com", "87953205", "lelli"));


	        subscriptionTypeRepo.add(SubscriptionType.of("123","crossfit", "fai un percorso", 10.0));
	        subscriptionTypeRepo.add(SubscriptionType.of("456", "corpo", "salta", 08.0));
	        subscriptionTypeRepo.add(SubscriptionType.of("789", "tira", "tira su", 15.0));
	        subscriptionTypeRepo.add(SubscriptionType.of("147", "zumba", "tira su", 15.0));



	        registrationRepo.add(Registration.of("123", "ad1v", subscriptionTypeRepo.getByName("crossfit").get(), LocalDate.now(), 10, 10, null, "cokle"));
	        registrationRepo.add(Registration.of("456", "adv", subscriptionTypeRepo.getByName("crossfit").get(), LocalDate.now(), 10, 10, null, "dado"));
	        registrationRepo.add(Registration.of("896", "fjas", subscriptionTypeRepo.getByName("crossfit").get(), LocalDate.now(), 10, 30, null,"anto"));
	        registrationRepo.add(Registration.of("789", "sgs", subscriptionTypeRepo.getByName("zumba").get(), LocalDate.now(), 10, 0, null,"manz"));
	        registrationRepo.add(Registration.of("147", "gsfw", subscriptionTypeRepo.getByName("zumba").get(), LocalDate.now(), 10, 20, null,"matti"));
            registrationRepo.add(Registration.of("258", "dw1a", subscriptionTypeRepo.getByName("crossfit").get(), LocalDate.now(), 10, 20, null, "jakova"));
            registrationRepo.add(Registration.of("369", "ddfw", subscriptionTypeRepo.getByName("zumba").get(), LocalDate.now(), 10, 20, null, "presti"));
            registrationRepo.add(Registration.of("951", "dw5a", subscriptionTypeRepo.getByName("crossfit").get(), LocalDate.now(), 10, 20, null, "lelli"));

             Exercise ex1 = new Exercise.ExerciseBuilder().name("Ex 1")
                    .executionMetric(ExecutionMetric.withTimer(10, 10))
                    .category(Category.FULL_BODY)
                    .buildExercise();

            trainingProgramRepo.add(new TrainingProgram.TrainingProgramBuilder()
                                     .customer(custDemo)
                                     .goal(Goal.BUILD_MUSCLE)
                                     .periodValidationFrom(parseDate("2019-04-04"))
                                     .periodValidationTo(parseDate("2019-05-05"))
                                     .addNewExercise(ex1)
                                     .addNewExercise(new Exercise.ExerciseBuilder().name("Ex 2")
                                             .executionMetric(ExecutionMetric.withRepetitions(10, 10))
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

            // Compile TrainingProgram form
           final Page compileTrainingProgram = new CompileTrainingProgramPage();
           final Controller compileTrainingCtrl = new CompileTrainingProgramController(navService, trainingProgramRepo);
           compileTrainingProgram.setController(compileTrainingCtrl);
           navService.registerPage(compileTrainingProgram);

           // Edit TrainingProgram form
          final Page editTrainingProgram = new EditTrainingProgramPage();
          final Controller editTrainingCtrl = new EditTrainingProgramController(navService, trainingProgramRepo);
          editTrainingProgram.setController(editTrainingCtrl);
          navService.registerPage(editTrainingProgram);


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
			final Controller infoclientCtrl = new InfoClientController(registrationRepo, customerRepo, bmirepo, navService, authService);
			infoclient.setController(infoclientCtrl);
			navService.registerPage(infoclient);

			// InfoClient
            final Page loginClient = new LoginClientPage();
            final Controller loginClientCtrl = new LoginClientController(customerRepo, navService, authService);
            loginClient.setController(loginClientCtrl);
            navService.registerPage(loginClient);

            // BMIClient
            final Page BMIClient = new BMIPage();
            final Controller BMICtrl = new BMIController(bmirepo, navService, authService);
            BMIClient.setController(BMICtrl);
            navService.registerPage(BMIClient);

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

	   private static Date parseDate(String date) {
	        try {
	            return new SimpleDateFormat("yyyy-MM-dd").parse(date);
	        } catch (ParseException e) {
	            return null;
	        }
	     }


	@Override
	public void stop() {

	}

	public static void main(String[] args) {
		launch(args);
	}
}
