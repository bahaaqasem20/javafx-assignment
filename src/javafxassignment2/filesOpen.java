/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javafxassignment2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Slider;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 *
 * @author BahaaEldeen Qasem
 * 120210574
 */
public class filesOpen extends Application{

    private TextArea textArea;  
    private MenuBar menuBar;
    private Menu fileMenu, editMenu;
    private MenuItem openItem, closeItem, exitItem, fontItem, colorItem;
    private FileChooser fileChooser;
    private BorderPane borderPane;
    private Scene scene;
    private Slider fontSizeSlider;

    
    @Override
    public void start(Stage primaryStage) throws Exception {
        fileChooser = new FileChooser();
//        File selectedFile = fileChooser.getSelectedFile(); 
//        Scanner scanner = new Scanner(selectedFile);
        
        menuBar = new MenuBar();
//        File Section "Menu"
        fileMenu = new Menu("File");
        openItem = new MenuItem("open");
        closeItem = new MenuItem("close");
        exitItem = new MenuItem("exit");
        fileMenu.getItems().addAll(openItem, closeItem, exitItem);
        
//     Edit Section "Menu"
       editMenu = new Menu("Edit");
       fontItem = new MenuItem("font");
       colorItem = new MenuItem("color");
       editMenu.getItems().addAll(fontItem, colorItem);
        
        menuBar.getMenus().addAll(fileMenu, editMenu);
        
//***********************************************************

//      Actions or Events for File menu
        exitItem.setOnAction(event ->{
               primaryStage.close();
        });
        openItem.setOnAction(event->{
            File selectedFile = fileChooser.showOpenDialog(primaryStage);
            if (selectedFile != null && selectedFile.getName().endsWith(".txt")){
                try{
                    Scanner scanner = new Scanner(selectedFile);
                    StringBuilder content = new StringBuilder();
                    while (scanner.hasNext()) {
                        content.append(scanner.nextLine()).append("\n");
                    }
                    scanner.close();
                    textArea.setText(content.toString());
                    textArea.setEditable(true);
                } catch (FileNotFoundException ex) {
                    Logger.getLogger(filesOpen.class.getName()).log(Level.SEVERE, null, ex);
                }
                
                System.out.println("open into textArea");
            }else{
                System.out.println("dont open into textArea");
            }
            
        });
        closeItem.setOnAction(event->{
            textArea.clear();
            textArea.setEditable(false);

        });
        
//      Actions or Events for Edit menu
        fontItem.setOnAction(event->{
//Edit Fonts by slider, like the example in lecture "Prog3_Ch2_Part2_JavaFX_Advanced_Controls_Lecture4"
            fontSizeSlider = new Slider(5, 35, 12);
            fontSizeSlider.setMajorTickUnit(5);
            fontSizeSlider.setMinorTickCount(4);
            fontSizeSlider.setShowTickLabels(true);
            fontSizeSlider.setShowTickMarks(true);
            fontSizeSlider.setSnapToTicks(true);
            
//         valueProperty() => for runtime changing   
           fontSizeSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
                textArea.setStyle("-fx-font-size:" + newVal.intValue() + "pt;");
           });
           
            Stage dialog = new Stage();
            dialog.setTitle("Change Font Size");

            Scene dialogScene = new Scene(fontSizeSlider, 300, 100);
            dialog.setScene(dialogScene);
            dialog.show();
                        
            System.out.println("Edit Font on textArea");
        });
        
        colorItem.setOnAction(event->{
//          show popup window  
            ComboBox<String> comboBoxColor = new ComboBox<>();
            comboBoxColor.getItems().addAll("Red", "Blue", "Black", "Green");
//          defult value 
            comboBoxColor.setValue("Black");
            
//          Open Dialog
            Stage dialog = new Stage();
            dialog.setTitle("Choose any color");
            
            Scene dialogScene = new Scene(comboBoxColor, 340, 140);
            dialog.setScene(dialogScene);
            dialog.show();
            
            comboBoxColor.setOnAction(e -> {
            String color = comboBoxColor.getValue();  
            textArea.setStyle("-fx-text-fill: " + color.toLowerCase() + ";");

    });
            
             
//          comboBoxColor.setOnAction(event->{});

            System.out.println("changing fonts color in textArea");
        });
        
//***********************************************************
        
        borderPane = new BorderPane();
        borderPane.setTop(menuBar);
                
        textArea = new TextArea();
        textArea.setEditable(false);
        textArea.setWrapText(true);
        //I use Font package, also I can use inline CSS like this => textArea.setStyle("-fx-font-size: 14pt;");
        textArea.setFont(Font.font(14));
        
        borderPane.setCenter(textArea);

        scene = new Scene(borderPane, 1000, 600);
        primaryStage.setTitle("Open File Assignment");
        primaryStage.setScene(scene);
        primaryStage.show();
         
    }
    
     public static void main(String[] args) {
        launch(args);
    }
    
}
