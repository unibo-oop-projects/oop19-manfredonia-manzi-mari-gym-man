package controller;

import javafx.application.Application;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.stage.*;


/**
 * 
 * @author sokol
 *
 */

public class InstructorFormApplication extends Application {
	

    @Override
    public void start(Stage primaryStage) throws Exception {
        final Parent root = FXMLLoader.load(getClass().getResource("instructor_form.fxml"));
        primaryStage.setTitle("Registration Form FXML Application");
        primaryStage.setScene(new Scene(root, 800, 500));
        primaryStage.show();        
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
