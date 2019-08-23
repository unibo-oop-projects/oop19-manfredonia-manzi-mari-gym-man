package application;

import gymman.customers.model.CustomerRepositoryImpl;
import gymman.customers.model.RegistrationRepositoryImpl;
import gymman.customers.model.SubscriptionTypeRepositoryImpl;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;

public class ControllerEasy  {

    private CustomerRepositoryImpl customerRepo;
    private SubscriptionTypeRepositoryImpl subscriptionRepo;
    private RegistrationRepositoryImpl registrationRepo;

    public ControllerEasy(
        CustomerRepositoryImpl customerRepo,
        SubscriptionTypeRepositoryImpl subscriptionRepo,
        RegistrationRepositoryImpl registrationRepo
    ) {
        this.customerRepo = customerRepo;
        this.subscriptionRepo = subscriptionRepo;
        this.registrationRepo = registrationRepo;
    }


    @FXML
    private Button btnConferma;

    @FXML
    private Button btnSearch;

    @FXML
    private TextField labelForSearch;

    @FXML
    private MenuButton menuBtnSubscriptionType;


    public void search() {
        if(this.labelForSearch.getText().isEmpty()) {
            System.out.println("è vuota");
        }
        else {
            System.out.println("non è vuota");
            //java.util.Optional<CustomerImpl> cs=customerRepo.getByUsername(this.labelForSearch.getText());
            // System.out.println(cs.get().getUsername());
        }

    }

    public void stampa(){
        System.out.println("funziona o no");
        System.out.println(this.labelForSearch.getText());
        this.labelForSearch.setText("antonio gay");
    }
}
