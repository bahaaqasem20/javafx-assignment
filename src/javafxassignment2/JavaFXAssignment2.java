
package javafxassignment2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.Arrays;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.SelectionMode;


/**
 *
 * @author BahaaEldeen Qasem
 * 120210574
 */
public class JavaFXAssignment2 extends Application {
    private String countries[] = {"France","US", "Japan",
        "Korea", "Palestine", "Egypt", "Erupe Union", "China", "Russa",
        "Alpania", "Turkey", "Brazil", "Argebtina", "Mexico", "Saudi Arabia",
        "Germany", "Australia", "Canada", "Italy", "UK", "Greece", "Sweden", "Switzerland"};
     
    private Label titleLabel, alertLabel; 
    private ListView<String> basicListView, copyListView;
    private Button copyButton;  
    
    @Override
    public void start(Stage primaryStage) {
        Arrays.sort(countries);
           
        titleLabel = new Label("Copy Program");
        titleLabel.setId("title-label");
       
        basicListView = new ListView(FXCollections.observableArrayList(countries));
        basicListView.setPrefSize(100, 160);
        basicListView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        
        copyListView = new ListView();
        copyListView.setPrefSize(100, 160);
        
        copyButton = new Button("Copy >>");
        
        alertLabel= new Label();
        alertLabel.setStyle("-fx-text-fill: red;");

        
        HBox hbox = new HBox(8, basicListView, copyButton, copyListView);
        hbox.setAlignment(Pos.CENTER);
        
        VBox mainVBox = new VBox(10, titleLabel, hbox, alertLabel);
        mainVBox.setPadding(new Insets(18));
        mainVBox.setAlignment(Pos.CENTER);
        
//       Logic code
        copyButton.setOnAction(event -> {
            ObservableList<String> selectedItems = basicListView.getSelectionModel().getSelectedItems();
            if(selectedItems.isEmpty()){
                alertLabel.setText("Choose a country!");
            }
            else{
                copyListView.getItems().addAll(selectedItems);
                alertLabel.setText(""); 
            }
        });
        
        FlowPane flowPane = new FlowPane(mainVBox);
        flowPane.setAlignment(Pos.CENTER);
        
        Scene scene = new Scene(flowPane);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        
        
        primaryStage.setScene(scene);
        primaryStage.setTitle("Assignment 2 Part 1.1");
        primaryStage.show();
        
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
