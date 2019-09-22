package gymman.ui.instructor;

import java.util.stream.Collectors;
import java.util.stream.Stream;

import gymman.customers.*;
import gymman.ui.*;
import gymman.ui.navigation.*;
import javafx.collections.*;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.image.*;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;

public class InstructorController implements Controller {

    private final CustomerRepository customerRepo;
    private final RegistrationRepository registrationRepo;

    private final NavigationService nav;

    private ObservableList<Customer> myList = FXCollections.observableArrayList();


    public InstructorController(
            NavigationService nav,
            CustomerRepository customerRepo,
            RegistrationRepository registrationRepo
            ) {
        this.nav = nav;
        this.customerRepo = customerRepo;
        this.registrationRepo = registrationRepo;
    }

    @FXML private Pane leftPane;

    @FXML private AnchorPane customerDetails;

    @FXML private ImageView programIcon, measureIcon, statisticIcon, deleteIcon;
    @FXML private ImageView copyIcon, pdfIcon, printIcon;

    @FXML private Label emailLabel, birthdayLabel, durationLabel, signInLabel, typeLabel;
    @FXML private Label cardNameLabel;

    @FXML private TableView<Customer> customersTable;

    @FXML private Button searchBtn;

    @FXML private TextField searchInputTxt;


    @FXML
    public void initialize() {
        TableColumn<Customer, String> surnameCol = new TableColumn<Customer, String>("Surname");
        TableColumn<Customer, String> nameCol = new TableColumn<Customer, String>("Name");
        TableColumn<Customer, String> codiceFiscaleCol = new TableColumn<Customer, String>("CF");
        TableColumn<Customer, String> telephoneCol = new TableColumn<Customer, String>("Contact");
        TableColumn<Customer, String> birthdayCol = new TableColumn<Customer, String>("Birthday");

        surnameCol.setCellValueFactory(new PropertyValueFactory<Customer, String>("lastName"));
        nameCol.setCellValueFactory(new PropertyValueFactory<Customer, String>("firstName"));
        codiceFiscaleCol.setCellValueFactory(new PropertyValueFactory<Customer, String>("fiscalCode"));
        telephoneCol.setCellValueFactory(new PropertyValueFactory<Customer, String>("telephoneNumber"));
        birthdayCol.setCellValueFactory(new PropertyValueFactory<Customer, String>("birthday"));

        attachListenerToRows();
        this.leftPane.setVisible(false);
        this.customersTable.getColumns().addAll(surnameCol,nameCol,codiceFiscaleCol,telephoneCol,birthdayCol);
        this.customersTable.setItems(getCustomers());
    }

    private void attachListenerToRows() {
        this.customersTable.setRowFactory(t-> {
            TableRow<Customer> row = new TableRow<>();
            row.setOnMouseClicked( event ->{
                if(!row.isEmpty() && event.getButton()== MouseButton.PRIMARY) {
                    // Clicked customer  = row.getItem()
                    passDataToController(row.getItem());
                    showCustomerCard(row.getItem());
                }
            });
            return row;
        });

    }

    private void showCustomerCard(Customer cd) {
        this.cardNameLabel.setText(cd.getFirstName()+ " " +cd.getLastName());
        this.birthdayLabel.setText(cd.getBirthday().toString());
        this.durationLabel.setText(subscriptionDuration(cd.getUserName()));
        this.typeLabel.setText(subscriptionType(cd.getUserName()));
        this.signInLabel.setText(signInDate(cd.getUserName()));
        this.emailLabel.setText(cd.getEmail());
        this.leftPane.setVisible(true);
    }

    private void passDataToController(Customer cd) {
        this.nav.getNavParams().set("selectedCustomer", cd);
       //this.nav.getNavParams().set("name", cd.getFirstName()+ " " +cd.getLastName());
       // this.nav.getNavParams().set("CF", cd.getFiscalCode());
       // this.nav.getNavParams().set("telephone", cd.getTelephoneNumber());
        //this.nav.getNavParams().set("signInDate", signInDate(cd.getUserName()));
        this.nav.getNavParams().set("type", subscriptionType(cd.getUserName()));
        this.nav.getNavParams().set("duration", subscriptionDuration(cd.getUserName()));
    }


    private String signInDate(String username) {
        return this.registrationRepo.getByUsername(username).get().getSigningDate().toString();
    }

    private String subscriptionDuration(String username) {
        return Integer.toString(this.registrationRepo.getByUsername(username).get().getDuration()) +" days";
    }

    private String subscriptionType(String username) {
        return this.registrationRepo.getByUsername(username).get().getType().getName();
    }

    @FXML
    public void onSearchTextChanged() {
        final String text = this.searchInputTxt.getText();
        if (text.trim().isEmpty()) {
            this.myList.setAll(this.customerRepo.getAll());
            return;
        }

        this.myList.setAll(Stream.of(this.customerRepo.searchByUserName(text).stream(),
                this.customerRepo.searchByFirstName(text).stream(),
                this.customerRepo.searchByLastName(text).stream()).flatMap(e->e).distinct().collect(Collectors.toList()));
    }

    private ObservableList<Customer> getCustomers(){
        this.myList.setAll(this.customerRepo.getAll());
        return this.myList;
    }


    @Override
    public void onDisplay() {
        this.myList.setAll(this.customerRepo.getItems());
    }

    public void callEditView() {
    }

    public void callProgramView()  {
          this.nav.navigate("trainingProgram");
    }

    public void callMeasureView() {
    }

    public void callStatisticView() {
    }

    public void callDeleteView() {
    }

    public void copyInfo() {
    }

    public void downloadPDF() {
    }

    public void print() {
    }

}
