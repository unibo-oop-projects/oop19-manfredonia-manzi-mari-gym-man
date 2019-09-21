package gymman.ui.instructor;

import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class TrainingProgramController implements Controller{

    private final NavigationService nav;

    public TrainingProgramController(NavigationService nav) {
        this.nav = nav;
    }


    @FXML
    private Label customerName, genderLabel, birthLabel, membershipLabel, statusLabel, goalLabel,
                  startLabel, renewalLabel, instructorNameLabel;


    @FXML
    public void initialize() {
        uploadDataToView();
    }


    @Override
    public void onDisplay() {
        uploadDataToView();
    }

    public void uploadDataToView() {
        final Object customerObj = this.nav.getNavParams().get("selectedCustomer");

        if(CustomerDemo.class.isInstance(customerObj)) {
            final CustomerDemo customer = CustomerDemo.class.cast(customerObj);
            this.customerName.setText(customer.name+ " " +customer.surname);
            this.genderLabel.setText(customer.gender);
            this.birthLabel.setText(customer.birthday);
            this.membershipLabel.setText(" xxx days");
            this.statusLabel.setText("Still Active");
            this.goalLabel.setText("Muscle build");
            this.startLabel.setText("20/20/2020");
            this.renewalLabel.setText("30/30/3030");
            this.instructorNameLabel.setText("Peteer Peter");
         }
    }


}
