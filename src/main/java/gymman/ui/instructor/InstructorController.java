package gymman.ui.instructor;

import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import gymman.auth.AuthService;
import gymman.auth.Permission;
import gymman.auth.PermissionImpl;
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
    private final AuthService authService;
    private final NavigationService nav;

    private Permission seeCustomers = new PermissionImpl("view_customers", "Vedi l'elenco dei clienti");


    private ObservableList<Customer> myList = FXCollections.observableArrayList();



    public InstructorController(
            NavigationService nav,
            CustomerRepository customerRepo,
            RegistrationRepository registrationRepo,
            AuthService auth
     ) {
        this.nav = nav;
        this.customerRepo = customerRepo;
        this.registrationRepo = registrationRepo;
        this.authService = auth;
        this.authService.registerPermission(seeCustomers);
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
        TableColumn<Customer, String> surnameCol = new TableColumn<Customer, String>("Cognome");
        TableColumn<Customer, String> nameCol = new TableColumn<Customer, String>("Nome");
        TableColumn<Customer, String> codiceFiscaleCol = new TableColumn<Customer, String>("CF");
        TableColumn<Customer, String> telephoneCol = new TableColumn<Customer, String>("Telefono");
        TableColumn<Customer, String> birthdayCol = new TableColumn<Customer, String>("Nato il");

        surnameCol.setCellValueFactory(new PropertyValueFactory<Customer, String>("lastname"));
        nameCol.setCellValueFactory(new PropertyValueFactory<Customer, String>("firstname"));
        codiceFiscaleCol.setCellValueFactory(new PropertyValueFactory<Customer, String>("fiscalCode"));
        telephoneCol.setCellValueFactory(new PropertyValueFactory<Customer, String>("telephoneNumber"));
        birthdayCol.setCellValueFactory(new PropertyValueFactory<Customer, String>("birthdate"));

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
                    passDataToController(this.nav, row.getItem());
                    showCustomerCard(row.getItem());
                }
            });
            return row;
        });

    }


    /*
     * Method to upload the customer card. If the customer has no
     * registration saved, throw NullPointerException.
     */
    private void showCustomerCard(Customer customer) {
       if(customer != null) {
            this.cardNameLabel.setText(customer.getFirstname()+ " " + customer.getLastname());
            this.birthdayLabel.setText(customer.getBirthdate().toString());
            this.durationLabel.setText(String.valueOf(subscriptionDuration(customer.getUsername())+" days"));
            this.typeLabel.setText(subscriptionType(customer.getUsername()));
            this.signInLabel.setText(signInDate(customer.getUsername()));
            this.emailLabel.setText(customer.getEmail());
            this.leftPane.setVisible(true);
        } else {
            throw new NullPointerException("Customer has not membership saved.");
        }

    }


    private void passDataToController(NavigationService nav, Customer customer) {
        nav.getNavParams().set("customer", customer);
        nav.getNavParams().set("type", subscriptionType(customer.getUsername()));
        nav.getNavParams().set("sinceDate", subscriptionSince(customer.getUsername()));
        nav.getNavParams().set("duration", subscriptionDuration(customer.getUsername()));

    }



    private String signInDate(final String username) {
        return this.registrationRepo.getByUsername(username).get().getSigningDate().toString();
    }

    private int subscriptionDuration(final String username) {
        return this.registrationRepo.getByUsername(username).get().getDuration();
    }

    private LocalDate subscriptionSince(final String username) {
        return this.registrationRepo.getByUsername(username).get().getSigningDate();
    }

    private String subscriptionType(final String username) {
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

    /**
     * Method to be called when the user has clicked to see the customer
     * training program.
     */
    public void callProgramView() {
        this.nav.navigate("page_trainingProgram");
    }

}
