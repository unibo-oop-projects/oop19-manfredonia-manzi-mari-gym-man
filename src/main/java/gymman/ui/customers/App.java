package gymman.ui.customers;

import java.time.LocalDate;

import gymman.common.DuplicateEntityException;
import gymman.customers.CustomerImpl;
import gymman.customers.CustomerRepositoryImpl;
import gymman.customers.RegistrationImpl;
import gymman.customers.RegistrationRepositoryImpl;
import gymman.customers.SubscriptionTypeImpl;
import gymman.customers.SubscriptionTypeRepositoryImpl;
import javafx.application.Application;
import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {


    @Override
	public void start(Stage primaryStage) throws Exception {
		CustomerRepositoryImpl customerRepo = new CustomerRepositoryImpl();
		SubscriptionTypeRepositoryImpl subscriptionRepo = new SubscriptionTypeRepositoryImpl();
		RegistrationRepositoryImpl registrationRepo = new RegistrationRepositoryImpl();

		customerRepo.add(new CustomerImpl("dado","daniele", "manfredonia", "fakd5k3lf", LocalDate.of(1998, 07, 10), "dado@gmail.com", "333333333333"));
		customerRepo.add(new CustomerImpl("anto","antonio", "manfredonia", "fksoppoerwp", LocalDate.of(1997, 02, 25), "anto@gmail.com", "3452195521"));
		customerRepo.add(new CustomerImpl("manz","matteo", "manzi", "mnbhdjka34sk",LocalDate.of(1996, 04, 18), "manz@gmail.com", "3469029484"));
		customerRepo.add(new CustomerImpl("matti","mattia", "mari", "mngkdj3j5", LocalDate.of(1996, 05, 20), "mat@gmail.com", "345667809"));
		subscriptionRepo.add(new SubscriptionTypeImpl("crossfit", "fai un percorso",10.0));
		subscriptionRepo.add(new SubscriptionTypeImpl("zumba", "salta",08.0));
		subscriptionRepo.add(new SubscriptionTypeImpl("pesi", "tira su",15.0));
		registrationRepo.add(new RegistrationImpl("dado", "adv", subscriptionRepo.getByName("crossfit").get(), LocalDate.now(), 6, 10,null));
		registrationRepo.add(new RegistrationImpl("anto", "fjafjs", subscriptionRepo.getByName("crossfit").get(), LocalDate.now(), 3, 30,null));
		registrationRepo.add(new RegistrationImpl("matteo", "sgs", subscriptionRepo.getByName("zumba").get(), LocalDate.now(), 2, 0,null));
		registrationRepo.add(new RegistrationImpl("mattia", "gsfw", subscriptionRepo.getByName("zumba").get(), LocalDate.now(), 12, 20,null));
		//CreateController cc = new CreateController(customerRepo, subscriptionRepo, registrationRepo);

		//SubscriptionController cs = new SubscriptionController(customerRepo, subscriptionRepo, registrationRepo);

		CreateSubscriptionController csc = new CreateSubscriptionController(customerRepo, subscriptionRepo, registrationRepo,navService);

		FXMLLoader loader = new FXMLLoader(getClass().getResource("creazioneAbbonamento.fxml"));
		loader.setController(csc);
		Parent root = loader.load();

		primaryStage.setScene(new Scene(root));
		primaryStage.show();
	}


    public static void main(String[] args) throws DuplicateEntityException {
        launch(args);
    }
}
