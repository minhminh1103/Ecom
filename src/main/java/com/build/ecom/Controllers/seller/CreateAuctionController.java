package com.build.ecom.Controllers.seller;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class CreateAuctionController {

    @FXML
    private TextField txtName;

    @FXML
    private TextArea txtDescription;

    @FXML
    private TextField txtStartPrice;

    @FXML
    private DatePicker startDate;

    @FXML
    private DatePicker endDate;

    @FXML
    public void handleCreate() {
        String name = txtName.getText();
        String desc = txtDescription.getText();
        String price = txtStartPrice.getText();

        System.out.println("Create Auction:");
        System.out.println("Name: " + name);
        System.out.println("Description: " + desc);
        System.out.println("Price: " + price);
        System.out.println("Start: " + startDate.getValue());
        System.out.println("End: " + endDate.getValue());
    }
}