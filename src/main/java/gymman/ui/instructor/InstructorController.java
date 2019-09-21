package gymman.ui.instructor;

import java.io.IOException;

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

    private final NavigationService nav;

    private ObservableList<CustomerDemo> myList = FXCollections.observableArrayList();


    public InstructorController(NavigationService nav) {
        this.nav = nav;
    }

    @FXML
    private Pane leftPane;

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
    private Label cardNameLabel;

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

        //this.cardNameLabel.setText("Prova");
        attachListenerToRows();
        this.leftPane.setVisible(false);
        this.customersTable.getItems().setAll(getCustomers());
    }

    private void attachListenerToRows() {
        this.customersTable.setRowFactory(t-> {
            TableRow<CustomerDemo> row = new TableRow<>();
            row.setOnMouseClicked( event ->{
                if(!row.isEmpty() && event.getButton()== MouseButton.PRIMARY) {
                    CustomerDemo clickedCustomer = row.getItem();
                    this.nav.getNavParams().set("selectedCustomer", row.getItem());
                    showCustomerCard(clickedCustomer);

                }
            });
            return row;
        });

    }

    private void showCustomerCard(CustomerDemo cd) {
        this.cardNameLabel.setText(cd.getName()+ " " +cd.getSurname());
        this.birthdayLabel.setText(cd.getBirthday());
        this.genderLabel.setText(cd.getGender());
        this.leftPane.setVisible(true);
    }




    @Override
    public void onDisplay() {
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
