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

		customerRepo.add(new CustomerImpl("dado"));
		customerRepo.add(new CustomerImpl("anto"));
		customerRepo.add(new CustomerImpl("matteo"));
		customerRepo.add(new CustomerImpl("mattia"));
		subscriptionRepo.add(new SubscriptionTypeImpl("crossfit", "fai un percorso",10.0));
		subscriptionRepo.add(new SubscriptionTypeImpl("zumba", "salta",08.0));
		subscriptionRepo.add(new SubscriptionTypeImpl("pesi", "tira su",15.0));
		registrationRepo.add(new RegistrationImpl("dado", "adv", subscriptionRepo.getByName("crossfit").get(), LocalDate.now(), 6, 10));
		registrationRepo.add(new RegistrationImpl("anto", "fjafjs", subscriptionRepo.getByName("crossfit").get(), LocalDate.now(), 3, 30));
		registrationRepo.add(new RegistrationImpl("matteo", "sgs", subscriptionRepo.getByName("zumba").get(), LocalDate.now(), 2, 0));
		registrationRepo.add(new RegistrationImpl("mattia", "gsfw", subscriptionRepo.getByName("zumba").get(), LocalDate.now(), 12, 20));
		//CreateController cc = new CreateController(customerRepo, subscriptionRepo, registrationRepo);

		//SubscriptionController cs = new SubscriptionController(customerRepo, subscriptionRepo, registrationRepo);

		CreateSubscriptionController csc = new CreateSubscriptionController(customerRepo, subscriptionRepo, registrationRepo);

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
