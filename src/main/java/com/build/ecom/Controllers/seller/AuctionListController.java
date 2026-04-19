package com.build.ecom.Controllers.seller;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class AuctionListController {

    @FXML
    private TableView<?> auctionTable;

    @FXML
    private TableColumn<?, ?> colId;

    @FXML
    private TableColumn<?, ?> colName;

    @FXML
    private TableColumn<?, ?> colStartPrice;

    @FXML
    private TableColumn<?, ?> colCurrentPrice;

    @FXML
    private TableColumn<?, ?> colStatus;

    @FXML
    public void initialize() {
        System.out.println("Auction list loaded");
    }

    @FXML
    public void handleEdit() {
        System.out.println("Edit clicked");
    }

    @FXML
    public void handleDelete() {
        System.out.println("Delete clicked");
    }

    @FXML
    public void handleRefresh() {
        System.out.println("Refresh clicked");
    }
}