package application;

import gymman.common.DuplicateEntityException;
import gymman.customers.model.CustomerImpl;
import gymman.customers.model.CustomerRepositoryImpl;
import gymman.customers.model.RegistrationRepositoryImpl;
import gymman.customers.model.SubscriptionTypeImpl;
import gymman.customers.model.SubscriptionTypeRepositoryImpl;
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
		subscriptionRepo.add(new SubscriptionTypeImpl("crossfit", "fai un percorso",10.0));
		subscriptionRepo.add(new SubscriptionTypeImpl("zumba", "salta",08.0));

		ControllerEasy ce = new ControllerEasy(customerRepo, subscriptionRepo, registrationRepo);

		FXMLLoader loader = new FXMLLoader(getClass().getResource("/gymman/customers/view/crea.fxml"));
		loader.setController(ce);
		Parent root = loader.load();

		primaryStage.setScene(new Scene(root));
		primaryStage.show();
	}


    public static void main(String[] args) throws DuplicateEntityException {
        launch(args);
    }
}
