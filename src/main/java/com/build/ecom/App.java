package com.build.ecom;

import com.build.ecom.Services.DatabaseService;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class App extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;

        // Initialize SQLite database & tables
        DatabaseService.initializeDatabase();

        showLogin();
        stage.setTitle("eCom — Chợ đấu giá trực tuyến");
        stage.setMinWidth(960);
        stage.setMinHeight(640);
        stage.show();
    }

    public static void showLogin() throws Exception {
        URL fxml = App.class.getResource("/Fxml/Login.fxml");
        Parent root = FXMLLoader.load(fxml);
        Scene scene = new Scene(root, 960, 680);
        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
    }

    public static void showAdmin() throws Exception {
        URL fxml = App.class.getResource("/Fxml/Admin/Admin.fxml");
        Parent root = FXMLLoader.load(fxml);
        Scene scene = new Scene(root, 1100, 700);
        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
    }

    public static void showClient() throws Exception {
        URL fxml = App.class.getResource("/Fxml/Client/Client.fxml");
        Parent root = FXMLLoader.load(fxml);
        Scene scene = new Scene(root, 1200, 760);
        primaryStage.setScene(scene);
        primaryStage.centerOnScreen();
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    @Override
    public void stop() {
        DatabaseService.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
