package gymman.ui.customers;

import gymman.common.DuplicateEntityException;
import gymman.customers.CustomerImpl;
import gymman.customers.CustomerRepositoryImpl;
import gymman.customers.RegistrationRepositoryImpl;
import gymman.customers.SubscriptionTypeImpl;
import gymman.customers.SubscriptionTypeRepositoryImpl;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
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

		CreateController cc = new CreateController(customerRepo, subscriptionRepo, registrationRepo);

		// SubscriptionController cs = new SubscriptionController(customerRepo, subscriptionRepo, registrationRepo);

		FXMLLoader loader = new FXMLLoader(getClass().getResource("crea.fxml"));
		loader.setController(cc);
		Parent root = loader.load();

		primaryStage.setScene(new Scene(root));
		primaryStage.show();
	}


    public static void main(String[] args) throws DuplicateEntityException {
        launch(args);
    }
}
