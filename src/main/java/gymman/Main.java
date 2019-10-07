package gymman;

import java.time.LocalDate;

import gymman.auth.AuthService;
import gymman.auth.AuthServiceImpl;
import gymman.auth.RoleRepository;
import gymman.auth.RoleRepositoryImpl;
import gymman.auth.UserRepository;
import gymman.auth.UserRepositoryImpl;
import gymman.customers.AdditionalServiceRepository;
import gymman.customers.AdditionalServiceRepositoryImpl;
import gymman.customers.Customer;
import gymman.customers.CustomerRepository;
import gymman.customers.CustomerRepositoryImpl;
import gymman.customers.Registration;
import gymman.customers.RegistrationRepository;
import gymman.customers.RegistrationRepositoryImpl;
import gymman.customers.SubscriptionType;
import gymman.customers.SubscriptionTypeRepository;
import gymman.customers.SubscriptionTypeRepositoryImpl;
import gymman.employees.EmployeeRepository;
import gymman.employees.EmployeeRepositoryImpl;
import gymman.tools.ToolsRepositoryImpl;
import gymman.ui.Controller;
import gymman.ui.Page;
import gymman.ui.app.AppController;
import gymman.ui.customers.AddCustomerPage;
import gymman.ui.customers.AddServicePage;
import gymman.ui.customers.AddSubscriptionPage;
import gymman.ui.customers.AdditionalServicePage;
import gymman.ui.customers.CreateCustomerController;
import gymman.ui.customers.CreateRegistrationController;
import gymman.ui.customers.CreateServiceController;
import gymman.ui.customers.CreateSubscriptionController;
import gymman.ui.customers.CustomerController;
import gymman.ui.customers.CustomerPage;
import gymman.ui.customers.RegistrationController;
import gymman.ui.customers.RegistrationPage;
import gymman.ui.customers.AddRegistrationPage;
import gymman.ui.customers.ServiceController;
import gymman.ui.customers.SubscriptionController;
import gymman.ui.customers.SubscriptionPage;
import gymman.ui.employees.EditEmployeeController;
import gymman.ui.employees.EditEmployeePage;
import gymman.ui.employees.EmployeesController;
import gymman.ui.employees.EmployeesPage;
import gymman.ui.instructor.InstructorController;
import gymman.ui.instructor.InstructorPage;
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
	public static final int WINDOW_WIDTH_MIN = 900;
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
			final EmployeeRepository employeeRepo = new EmployeeRepositoryImpl();
		    final CustomerRepository customerRepo = new CustomerRepositoryImpl();
		    final RegistrationRepository registrationRepo = new RegistrationRepositoryImpl();
		    final SubscriptionTypeRepository subscriptionTypeRepo = new SubscriptionTypeRepositoryImpl();
		    final ToolsRepositoryImpl toolsrepository =  new ToolsRepositoryImpl();

		    final AdditionalServiceRepository serviceRepo=new AdditionalServiceRepositoryImpl();


		    Customer.CustomerBuilder customerBuilder = Customer.builder()
                    .firstname("Matteo")
                        .lastname("Manzi")
                        .fiscalCode("MNZMTT95E22C573O")
                        .birthdate(LocalDate.of(1995, 05, 22))
                        .email("ad@gmail.com")
                        .telephoneNumber("3317426961")
                        .username("ad");
             customerRepo.add(customerBuilder.build());

            customerBuilder = Customer.builder()
                          .firstname("daniele")
                          .lastname("Manfredonia")
                          .fiscalCode("MNZMTT84E22C573O")
                          .birthdate(LocalDate.of(1995, 05, 22))
                          .email("da@gmail.com")
                          .telephoneNumber("3317426966")
                          .username("da");
                   customerRepo.add(customerBuilder.build());

                   Customer c = Customer.builder()
                           .firstname("Mario")
                           .lastname("Rossi")
                           .username("mRed")
                           .fiscalCode("RSSMRA80A01H199L")
                           .birthdate(LocalDate.of(1980, 1, 1))
                           .email("mariorossi@gmail.com")
                           .telephoneNumber("3312468247")
                           .build();
                   customerRepo.add(c);
                   SubscriptionType s = SubscriptionType.builder().name("sala pesi").description("tirare su pesi").unitPrice(10).build();
                   subscriptionTypeRepo.add(s);
                   Registration r = Registration.builder().username(c.getUsername())
                           .IDClient(c.getId())
                           .type(s)
                           .signingDate(LocalDate.of(2020, 1, 1))
                           .duration(4)
                           .discount(10)
                           .additionalService(null).build();
                   registrationRepo.add(r);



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
            final Controller customerCtrl = new CustomerController(customerRepo, navService, authService);
            customer.setController(customerCtrl);
            navService.registerPage(customer);

            // New Customer
            final Page addCustomer = new AddCustomerPage();
            final Controller createCustomerCtrl = new CreateCustomerController(customerRepo, navService);
            addCustomer.setController(createCustomerCtrl);
            navService.registerPage(addCustomer);

            // Registration
            final Page registration = new RegistrationPage();
            final Controller registrationCtrl = new RegistrationController(registrationRepo,navService,authService);
            registration.setController(registrationCtrl);
            navService.registerPage(registration);

		    // New Registration
		    final Page addRegistration = new AddRegistrationPage();
		    final Controller createRegistrationCtrl = new CreateRegistrationController(customerRepo, subscriptionTypeRepo, registrationRepo,serviceRepo,navService);
		    addRegistration.setController(createRegistrationCtrl);
		    navService.registerPage(addRegistration);

		    // Subscription
		    final Page subscription = new SubscriptionPage();
		    final Controller subscriptionCtrl = new SubscriptionController(subscriptionTypeRepo, navService, authService);
		    subscription.setController(subscriptionCtrl);
		    navService.registerPage(subscription);

		    // New Subscription
		    final Page addSubscription = new AddSubscriptionPage();
		    final Controller createSubscriptionCtrl = new CreateSubscriptionController(subscriptionTypeRepo, navService);
		    addSubscription.setController(createSubscriptionCtrl);
		    navService.registerPage(addSubscription);

		    // AdditionalService
		    final Page additionalService = new AdditionalServicePage();
            final Controller addServiceCtrl = new ServiceController(serviceRepo,navService,authService);
            additionalService.setController(addServiceCtrl);
            navService.registerPage(additionalService);

		    // New AdditionalService
            final Page addService = new AddServicePage();
            final Controller createServiceCtrl = new CreateServiceController(serviceRepo,navService);
            addService.setController(createServiceCtrl);
            navService.registerPage(addService);

		    // Instructor form
		    final Page instructor = new InstructorPage();
		    final Controller instructorCtrl = new InstructorController();
		    instructor.setController(instructorCtrl);
			navService.registerPage(instructor);

			// Tools
			final Page tools = new ToolsPage();
			final Controller toolsCtrl = new ToolsController(toolsrepository, navService, authService);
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
