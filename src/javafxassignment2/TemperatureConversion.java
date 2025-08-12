
package javafxassignment2;


import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


/**
 *
 * @author BahaaEldeen Qasem
 * 120210574
 */
public class TemperatureConversion extends Application {
    private Label titleLabel, resultLabel;
    private TextField inputCelsius; 
    private RadioButton fahrenhiteRadioButton, kelvinRadioButton;
    private double result;
    private ToggleGroup toggleGroup;
    private Button convertButton;
    
    @Override
    public void start(Stage primaryStage) {
      titleLabel = new Label("Enter Celsius Temperature");
      inputCelsius = new TextField();
      
      
      resultLabel = new Label("New Temperature is: "+ result);
      
      fahrenhiteRadioButton = new RadioButton("Fahrenhite");
      kelvinRadioButton = new RadioButton("Kelvin");
      toggleGroup = new ToggleGroup();
      
      fahrenhiteRadioButton.setToggleGroup(toggleGroup);
      kelvinRadioButton.setToggleGroup(toggleGroup);
      
      convertButton = new Button("Convert");
      
      convertButton.setOnAction(event->{
          if (fahrenhiteRadioButton.isSelected()) {
              try{
                double celsiusValue = Integer.parseInt(inputCelsius.getText());
                result = celsiusValue * 9 / 5 + 32; 
                resultLabel.setText("New Temperature is: " + result);
              }
              catch (NumberFormatException numberException){
                resultLabel.setText("Please Enter a number!");

              }
                
          }
          else if(kelvinRadioButton.isSelected()){
               try{
                double celsiusValue = Integer.parseInt(inputCelsius.getText());
                result = celsiusValue + 273.15; 
                resultLabel.setText("New Temperature is: " + result);  
               }
               catch (NumberFormatException numberException){
                resultLabel.setText("Please Enter a number!");

               }
            }
          else{
            resultLabel.setText("Please Enter a number and choose fahrenhite or kelvin!");

          }
      });
//      fahrenhiteRadioButton.setOnAction(event -> {
//          double celsiusValue = Integer.parseInt(inputCelsius.getText());
//          result = celsiusValue * 9 / 5 + 32; 
//          resultLabel.setText("New Temperature is: " + result);
//      });
//      
//      kelvinRadioButton.setOnAction(event -> {
//          double celsiusValue = Integer.parseInt(inputCelsius.getText());
//          result = celsiusValue + 273.15; 
//          resultLabel.setText("New Temperature is: " + result);
//      });
      
      HBox hbox = new HBox(10, fahrenhiteRadioButton, kelvinRadioButton);
      hbox.setAlignment(Pos.CENTER);
        
      VBox mainVBox = new VBox(10, titleLabel,inputCelsius, hbox, convertButton, resultLabel);
      mainVBox.setPadding(new Insets(18));
      mainVBox.setAlignment(Pos.CENTER);
      
       FlowPane flowPane = new FlowPane(mainVBox);
       flowPane.setAlignment(Pos.CENTER);
       
       Scene scene = new Scene(flowPane);
      
       primaryStage.setScene(scene);
       primaryStage.setTitle("Assignment 2 Part 1.2");
       primaryStage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
