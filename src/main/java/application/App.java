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
        Parent root = FXMLLoader.load(getClass().getResource("/gymman/customers/view/crea.fxml"));

        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }
    

    public static void main(String[] args) throws DuplicateEntityException {
    	
    	CustomerRepositoryImpl customerRepo=new CustomerRepositoryImpl();
    	SubscriptionTypeRepositoryImpl subscriptionRepo=new SubscriptionTypeRepositoryImpl();
    	RegistrationRepositoryImpl registrationRepo=new RegistrationRepositoryImpl();
    	customerRepo.add(new CustomerImpl("abc", "dado"));
    	subscriptionRepo.add(new SubscriptionTypeImpl("crf", "crossfit", "fai un percorso",10.0));
    	
    	//ControllerEasy ce=new ControllerEasy(customerRepo, subscriptionRepo, registrationRepo);
    	launch(args);
    }
}
