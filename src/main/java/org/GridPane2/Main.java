package org.GridPane2;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import static javafx.application.Application.launch;


public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage stage) {
        //Creamos los botones
        Button button = new Button("Boton1");
        Button button2 = new Button("Boton2");
        Button button3 = new Button("Boton3");
        Button button4 = new Button("Boton4");
        Button button5 = new Button("Boton5");
        Button button6 = new Button("Boton6");
        //Creamos el gridPane
        GridPane gridPane = new GridPane();
        //Ponemos los botones en el gridPane para hacer una cuadricula
        gridPane.add(button,0,0);
        gridPane.add(button2,0,1);
        gridPane.add(button3,0,2);
        gridPane.add(button4,1,0);
        gridPane.add(button5,1,1);
        gridPane.add(button6,1,2);
        Scene scene = new Scene(gridPane,150,200);
        stage.setTitle("GridPane");
        stage.setScene(scene);
        stage.show();
    }
}
