package gymman.ui.instructor;

import java.io.IOException;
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

    @FXML private Label emailLabel, birthdayLabel, membershipLabel, statusLabel;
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
                    Customer clickedCustomer = row.getItem();
                    this.nav.getNavParams().set("selectedCustomer", row.getItem());
                    showCustomerCard(clickedCustomer);
                }
            });
            return row;
        });

    }

    private void showCustomerCard(Customer cd) {
        this.cardNameLabel.setText(cd.getFirstName()+ " " +cd.getLastName());
        this.birthdayLabel.setText(cd.getBirthday().toString());
        this.emailLabel.setText(cd.getEmail());
        this.leftPane.setVisible(true);
    }

/*
 * Duhet me rregullu card Details me vu naj te dhane prej Subsciptions
 *
*/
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
        System.out.println(myList);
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
        System.out.println("I called another view: EDIT");
    }

    public void callProgramView() throws IOException {
        System.out.println("I called another view: PROGRAM");

        this.nav.navigate("trainingProgram");
    }

    public void callMeasureView() {
        System.out.println("I called another view: MEASURE");
    }

    public void callStatisticView() {
        System.out.println("I called another view: STATISTIC");
    }

    public void callDeleteView() {
        System.out.println("I called another view: DELETE");
    }

    public void copyInfo() {
        System.out.println("I called: COPY");
    }

    public void downloadPDF() {
        System.out.println("I called: PDF");
    }

    public void print() {
        System.out.println("I called: PRINT");
    }

}
