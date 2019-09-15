package gymman.ui.instructor;

import gymman.ui.Controller;
import gymman.ui.navigation.NavigationService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.*;
import javafx.scene.layout.AnchorPane;

public class InstructorController implements Controller {

    private final NavigationService nav;

    private ObservableList<CustomerDemo> myList = FXCollections.observableArrayList();


    public InstructorController(NavigationService nav) {
        this.nav = nav;
    }


    @FXML
    private TableColumn<CustomerDemo, String> surnameCol;

    @FXML
    private TableColumn<CustomerDemo, String> nameCol;

    @FXML
    private TableColumn<CustomerDemo, String> codiceFiscaleCol;

    @FXML
    private TableColumn<CustomerDemo, String> genderCol;

    @FXML
    private TableColumn<CustomerDemo, String> birthdayCol;

    @FXML
    private AnchorPane customerDetails;

    @FXML
    private ImageView programIcon, measureIcon, statisticIcon, deleteIcon;

    @FXML
    private Label genderLabel, birthdayLabel, membershipLabel, statusLabel;

    @FXML
    private ImageView copyIcon, pdfIcon, printIcon;

    @FXML
    private TableView<CustomerDemo> customersTable;

    @FXML
    private Button searchBtn;

    @FXML
    private TextField searchInputTxt;


    private ObservableList<CustomerDemo>  getCustomers(){

        this.myList.add(new CustomerDemo("Mattia", "Guri", "CF1234", "Male", "20/02/2015"));
        this.myList.add(new CustomerDemo("Sokol", "Fette", "CF1234", "Male", "27/02/2015"));
        this.myList.add(new CustomerDemo("Maria", "Deaw", "CF1234", "Female", "20/02/2015"));

        return this.myList;
    }

    public void search() {

    }

    @FXML
    public void initialize() {
        this.nameCol.setCellValueFactory(new PropertyValueFactory<CustomerDemo, String>("name"));
        this.surnameCol.setCellValueFactory(new PropertyValueFactory<CustomerDemo, String>("surname"));
        this.codiceFiscaleCol.setCellValueFactory(new PropertyValueFactory<CustomerDemo, String>("codiceFiscale"));
        this.genderCol.setCellValueFactory(new PropertyValueFactory<CustomerDemo, String>("gender"));
        this.birthdayCol.setCellValueFactory(new PropertyValueFactory<CustomerDemo, String>("birthday"));

        this.customersTable.getItems().setAll(getCustomers());


    }



    @Override
    public void onInit() {
        this.genderLabel.setText("This");
    }

    @Override
    public void onDisplay() {
    }

    public void callEditView() {
        System.out.println("I called another view: EDIT");
    }

    public void callProgramView() {
        this.nav.navigate("trainingProgram");
        System.out.println("I called another view: PROGRAM");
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
