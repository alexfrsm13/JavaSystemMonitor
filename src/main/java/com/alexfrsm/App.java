package com.alexfrsm;

import com.alexfrsm.controller.DashboardController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Scene scene;
    private DashboardController controller;

    @Override
    public void start(Stage stage) throws IOException {
        // Carrega o FXML
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/layout/dashboard.fxml"));
        Parent root = fxmlLoader.load();

        // Captura o controller para poder desligar as threads depois
        controller = fxmlLoader.getController();

        scene = new Scene(root, 800, 600);
        stage.setTitle("System Monitor Pro");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() throws Exception {
        // Garante que as threads morrem ao fechar a janela
        if (controller != null) {
            controller.shutdown();
        }
        super.stop();
    }

    public static void main(String[] args) {
        launch();
    }
}