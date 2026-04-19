package com.build.ecom.Controllers.seller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class OrdersController {

    @FXML
    private TableView<?> ordersTable;

    @FXML
    private ComboBox<String> statusFilter;

    @FXML
    private TextField searchField;

    @FXML
    public void initialize() {
        statusFilter.getItems().addAll(
                "All", "Pending", "Shipped", "Completed"
        );

        System.out.println("Orders loaded");
    }

    @FXML
    public void handleSearch() {
        System.out.println("Search: " + searchField.getText());
    }

    @FXML
    public void handleRefresh() {
        System.out.println("Refresh clicked");
    }

    @FXML
    public void handleShip() {
        System.out.println("Mark as shipped");
    }

    @FXML
    public void handleViewDetail() {
        System.out.println("View detail");
    }
}