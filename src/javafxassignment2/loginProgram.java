/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javafxassignment2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author BahaaEldeen Qasem
 * 120210574
 */
public class loginProgram extends Application {

     private Label helloLabel ,usernameLabel, passwordLabel;
     private TextField usernameTextField;
     private PasswordField passwordField;
     private Button loginButton, exitButton;
    @Override
    public void start(Stage primaryStage) throws Exception {
        helloLabel = new Label("Welcome Back!");
        helloLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        usernameLabel = new Label("Username:");
        
        usernameTextField = new TextField();
        usernameTextField.setPromptText("Enter username");
        
        passwordLabel = new Label("Password:");
        
        passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        loginButton = new Button("Login");
        loginButton.setStyle("-fx-background-color: darkgreen; -fx-text-fill: white; -fx-min-width: 80px; -fx-min-height: 20px;");
        
        exitButton = new Button("Exit");
        exitButton.setStyle("-fx-background-color: tomato; -fx-text-fill: white; -fx-min-width: 80px; -fx-min-height: 20px;");
        
        HBox usernameHbox = new HBox(10, usernameLabel, usernameTextField);
        HBox passwordHbox = new HBox(10, passwordLabel, passwordField);
        HBox buttons = new HBox(10, loginButton, exitButton);
//        buttons.setAlignment(Pos.BASELINE_RIGHT);
        
        VBox mainVbox = new VBox(10);
        mainVbox.setAlignment(Pos.BASELINE_LEFT);
        mainVbox.setPadding(new Insets(20));
        mainVbox.getChildren().addAll(helloLabel, usernameHbox, passwordHbox, buttons);
        
        Scene scene = new Scene(mainVbox,300, 300);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Login Page");
        primaryStage.show();
       
      
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
