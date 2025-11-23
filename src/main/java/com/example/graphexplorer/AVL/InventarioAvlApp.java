package com.example.graphexplorer.AVL;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class InventarioAvlApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        URL fxmlUrl = InventarioAvlApp.class.getResource("inventario_avl_view.fxml");

        FXMLLoader loader = new FXMLLoader(fxmlUrl);
        Scene scene = new Scene(loader.load());
        stage.setTitle("Inventario AVL");
        stage.setScene(scene);
        stage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
