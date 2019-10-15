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
import gymman.customers.Customer.Gender;
import gymman.employees.EmployeeRepository;
import gymman.employees.EmployeeRepositoryImpl;
import gymman.fitness.TrainingProgramPlanRepository;
import gymman.fitness.TrainingProgramPlanRepositoryImpl;
import gymman.infoclient.BmiRepository;
import gymman.tool.ToolRepository;
import gymman.ui.Controller;
import gymman.ui.Page;
import gymman.ui.app.AppController;
import gymman.ui.customers.AddCustomerPage;
import gymman.ui.customers.AddRegistrationPage;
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
import gymman.ui.customers.ServiceController;
import gymman.ui.customers.SubscriptionController;
import gymman.ui.customers.SubscriptionPage;
import gymman.ui.employees.EditEmployeeController;
import gymman.ui.employees.EditEmployeePage;
import gymman.ui.employees.EmployeesController;
import gymman.ui.employees.EmployeesPage;
import gymman.ui.infoclient.BMIController;
import gymman.ui.infoclient.BMIPage;
import gymman.ui.infoclient.InfoClientController;
import gymman.ui.infoclient.InfoClientPage;
import gymman.ui.infoclient.LoginClientController;
import gymman.ui.infoclient.LoginClientPage;
import gymman.ui.instructor.CompileTrainingProgramController;
import gymman.ui.instructor.CompileTrainingProgramPage;
import gymman.ui.instructor.EditTrainingProgramController;
import gymman.ui.instructor.EditTrainingProgramPage;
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
import gymman.ui.tool.NewToolController;
import gymman.ui.tool.NewToolPage;
import gymman.ui.tool.ToolController;
import gymman.ui.tool.ToolPage;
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
    public void start(final Stage primaryStage) {
        try {
            // Repositories
            final UserRepository userRepo = new UserRepositoryImpl();
            final RoleRepository roleRepo = new RoleRepositoryImpl();
            final EmployeeRepository employeeRepo = new EmployeeRepositoryImpl();
            final CustomerRepository customerRepo = new CustomerRepositoryImpl();
            final RegistrationRepository registrationRepo = new RegistrationRepositoryImpl();
            final SubscriptionTypeRepository subscriptionTypeRepo = new SubscriptionTypeRepositoryImpl();
            final ToolRepository toolrepository = new ToolRepository();
            final AdditionalServiceRepository serviceRepo = new AdditionalServiceRepositoryImpl();
            final TrainingProgramPlanRepository trainingProgramRepo = new TrainingProgramPlanRepositoryImpl();
            final BmiRepository bmirepo = new BmiRepository();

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
            final Controller registrationCtrl = new RegistrationController(registrationRepo, navService, authService);
            registration.setController(registrationCtrl);
            navService.registerPage(registration);

            // New Registration
            final Page addRegistration = new AddRegistrationPage();
            final Controller createRegistrationCtrl = new CreateRegistrationController(customerRepo, subscriptionTypeRepo, registrationRepo, serviceRepo, navService);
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
            final Controller addServiceCtrl = new ServiceController(serviceRepo, navService, authService);
            additionalService.setController(addServiceCtrl);
            navService.registerPage(additionalService);

            // New AdditionalService
            final Page addService = new AddServicePage();
            final Controller createServiceCtrl = new CreateServiceController(serviceRepo, navService);
            addService.setController(createServiceCtrl);
            navService.registerPage(addService);

            // Instructor form
            final Page instructor = new InstructorPage();
            final Controller instructorCtrl = new InstructorController(navService, customerRepo, registrationRepo, authService);
            instructor.setController(instructorCtrl);
            navService.registerPage(instructor);

            // TrainingProgram form
            final Page trainingProgram = new TrainingProgramPage();
            final Controller trainingProgramCtrl = new TrainingProgramController(navService, trainingProgramRepo, authService);
            trainingProgram.setController(trainingProgramCtrl);
            navService.registerPage(trainingProgram);

            // Tool
            final Page tool = new NewToolPage();
            final Controller toolCtrl = new NewToolController(toolrepository, navService);
            tool.setController(toolCtrl);
            navService.registerPage(tool);

            // Compile TrainingProgram form
            final Page compileTrainingProgram = new CompileTrainingProgramPage();
            final Controller compileTrainingCtrl = new CompileTrainingProgramController(navService, trainingProgramRepo, authService);
            compileTrainingProgram.setController(compileTrainingCtrl);
            navService.registerPage(compileTrainingProgram);

            // Edit TrainingProgram form
            final Page editTrainingProgram = new EditTrainingProgramPage();
            final Controller editTrainingCtrl = new EditTrainingProgramController(navService, trainingProgramRepo, authService);
            editTrainingProgram.setController(editTrainingCtrl);
            navService.registerPage(editTrainingProgram);

            // SearchTools
            final Page searchtool = new ToolPage();
            final Controller searchtoolCtrl = new ToolController(toolrepository, navService, authService);
            searchtool.setController(searchtoolCtrl);
            navService.registerPage(searchtool);

            // InfoClient
            final Page infoclient = new InfoClientPage();
            final Controller infoclientCtrl = new InfoClientController(serviceRepo, registrationRepo, bmirepo, navService);
            infoclient.setController(infoclientCtrl);
            navService.registerPage(infoclient);

            // InfoClient
            final Page loginClient = new LoginClientPage();
            final Controller loginClientCtrl = new LoginClientController(customerRepo, navService);
            loginClient.setController(loginClientCtrl);
            navService.registerPage(loginClient);

            // BMIClient
            final Page BMIClient = new BMIPage();
            final Controller BMICtrl = new BMIController(bmirepo, navService);
            BMIClient.setController(BMICtrl);
            navService.registerPage(BMIClient);

            Customer c1 = Customer.builder()
				.firstname("Matteo")
				.lastname("Manzi")
                .username("ad")
				.fiscalCode("MNZMTT95E22C573O")
				.birthdate(LocalDate.of(1995, 05, 22))
				.email("ad@gmail.com")
				.telephoneNumber("3317426961")
                .build();

            customerRepo.add(c1);

            Customer c2 = Customer.builder()
				.firstname("daniele")
				.lastname("Manfredonia")
				.fiscalCode("MNZMTT84E22C573O")
				.birthdate(LocalDate.of(1995, 05, 22))
				.email("da@gmail.com")
				.telephoneNumber("3317426966")
				.username("da")
				.build();
            customerRepo.add(c2);

			Customer c3 = Customer.builder()
				.firstname("Mario")
				.lastname("Rossi")
				.username("ma")
				.fiscalCode("RSSMRA80A01H199L")
				.birthdate(LocalDate.of(1980, 1, 1))
				.email("ma@gmail.com")
				.telephoneNumber("3312468247")
				.build();
			customerRepo.add(c3);
			SubscriptionType s = SubscriptionType.builder().name("sala pesi").description("tirare su pesi").unitPrice(10).build();
			subscriptionTypeRepo.add(s);

			Registration r = Registration.builder()
			    .username(c1.getUsername())
				.idClient(c1.getId())
				.type(s)
				.signingDate(LocalDate.of(2020, 1, 1))
				.duration(4)
				.discount(10)
				.additionalService(null).build();
			registrationRepo.add(r);

	         Registration r1 = Registration.builder()
	                 .username(c2.getUsername())
	                 .idClient(c2.getId())
	                 .type(s)
	                 .signingDate(LocalDate.of(2020, 1, 1))
	                 .duration(4)
	                 .discount(10)
	                 .additionalService(null).build();
	         registrationRepo.add(r1);

	           Registration r2 = Registration.builder()
	                     .username(c3.getUsername())
	                     .idClient(c3.getId())
	                     .type(s)
	                     .signingDate(LocalDate.of(2020, 1, 1))
	                     .duration(4)
	                     .discount(10)
	                     .additionalService(null).build();
	           registrationRepo.add(r2);

            Customer.CustomerBuilder customerBuilder = Customer.builder()
                .firstname("Matteo")
                .lastname("Manzi")
                .fiscalCode("MNZMTT95E22C573O")
                .gender(Gender.M)
                .birthdate(LocalDate.of(1995, 05, 22))
                .email("ad@gmail.com")
                .telephoneNumber("3317426961")
                .username("ad");
            customerRepo.add(customerBuilder.build());

            customerBuilder = Customer.builder()
                .firstname("daniele")
                .lastname("Manfredonia")
                .gender(Gender.M)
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
                .gender(Gender.M)
                .fiscalCode("RSSMRA80A01H199L")
                .birthdate(LocalDate.of(1980, 1, 1))
                .email("mariorossi@gmail.com")
                .telephoneNumber("3312468247")
                .build();
            customerRepo.add(c);
            SubscriptionType s1 = SubscriptionType.builder().name("sala pesi").description("tirare su pesi").unitPrice(10).build();
            subscriptionTypeRepo.add(s1);

            Registration r3 = Registration.builder().username(c.getUsername())
                .idClient(c.getId())
                .type(s1)
                .signingDate(LocalDate.of(2020, 01, 01))
                .duration(4)
                .discount(10)
                .additionalService(null).build();
            registrationRepo.add(r);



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
        } catch (Exception e) {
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
