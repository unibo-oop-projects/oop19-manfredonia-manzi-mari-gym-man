package gymman.ui.instructor;

import gymman.customers.*;
import gymman.fitness.*;
import gymman.ui.Controller;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.*;

public class InstructorController implements Controller {


    private TrainingProgramPlanRepository programRepo;
    private java.util.Optional<Customer> customer;

   /* public InstructorController(TrainingProgramPlanRepository programRepo) {
        this.programRepo = programRepo;
    } */

    @FXML
    private ImageView programIcon, measureIcon, statisticIcon, deleteIcon;

    @FXML
    private Label nameLab, birthdayLab, genderLab, membershipLab, statusLab;

    @FXML
    private ImageView copyIcon, pdfIcon, printIcon;

    @FXML
    private TableView<Customer> customersTable;

    @FXML
    private Button searchBtn;

    @FXML
    private TextField searchInputTxt;


    public void search() {

    }

    @Override
    public void onInit() {
        // TODO Auto-generated method stub

    }

    @Override
    public void onDisplay() {
        // TODO Auto-generated method stub

    }

    public void callEditView() {
        System.out.println("I called another view: EDIT");
    }

    public void callProgramView() {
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
