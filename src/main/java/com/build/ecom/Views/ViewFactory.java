package com.build.ecom.Views;

import com.build.ecom.Controllers.Admin.AdminController;
import com.build.ecom.Controllers.Client.ClientController;
import com.build.ecom.Controllers.LoginController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class ViewFactory {

    private static ViewFactory instance;
    private Stage primaryStage;

    private ViewFactory() {}

    public static ViewFactory getInstance() {
        if (instance == null) {
            instance = new ViewFactory();
        }
        return instance;
    }

    public void setPrimaryStage (Stage stage) {
        this.primaryStage = stage;
        primaryStage.setTitle("ECOM - Auction Marketplace");
        primaryStage.setMinWidth(1100);
        primaryStage.setMinHeight(700);
        primaryStage.setWidth(1280);
        primaryStage.setHeight(800);

    }

    public Stage getPrimaryStage() {return primaryStage; }


    public void showLogin() throws Exception {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/Fxml/Login.fxml")
            );
            Parent root = loader.load();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(
                    Objects.requireNonNull(getClass().getResource("/Styles/login.css")).toExternalForm()
            );
            scene.getStylesheets().add(
                    Objects.requireNonNull(getClass().getResource("/Styles/style.css")).toExternalForm()
            );
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void showAdmin() throws Exception {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/Fxml/Admin/Admin.fxml")
            );
            Parent root = loader.load();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(
                    Objects.requireNonNull(getClass().getResource("/Styles/style.css")).toExternalForm()
            );
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void showClient() throws Exception {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/Fxml/Client/Client.fxml")
            );
            Parent root = loader.load();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(
                    Objects.requireNonNull(getClass().getResource("/Styles/style.css")).toExternalForm()
            );
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
