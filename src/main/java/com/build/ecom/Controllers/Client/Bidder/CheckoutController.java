package com.build.ecom.Controllers.Client.Bidder;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class CheckoutController implements Initializable {

    @FXML private Label productNameLabel, productCategoryLabel, sellerLabel;
    @FXML private Label winningPrice, serviceFee, totalPrice;
    @FXML private ComboBox<String> paymentMethodCombo;
    @FXML private TextArea addressField, noteField;
    @FXML private Label checkoutError;

    private double winning = 0;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        paymentMethodCombo.getItems().addAll(
                "Chuyển khoản ngân hàng",
                "Ví điện tử MoMo",
                "Ví ZaloPay",
                "Thanh toán khi nhận hàng"
        );
        paymentMethodCombo.getSelectionModel().selectFirst();
    }

    /** Called programmatically to pass auction data. */
    public void setAuctionData(String product, String category, String seller, double price) {
        productNameLabel.setText(product);
        productCategoryLabel.setText(category);
        sellerLabel.setText("Người bán: " + seller);
        winning = price;
        double fee   = price * 0.02;
        double total = price + fee;

        java.text.NumberFormat fmt =
                java.text.NumberFormat.getInstance(new java.util.Locale("vi", "VN"));
        winningPrice.setText(fmt.format((long) winning) + "đ");
        serviceFee.setText(fmt.format((long) fee) + "đ");
        totalPrice.setText(fmt.format((long) total) + "đ");
    }

    @FXML
    private void handleCheckout() {
        if (addressField.getText().isBlank()) {
            checkoutError.setText("⚠ Vui lòng nhập địa chỉ giao hàng.");
            return;
        }
        if (paymentMethodCombo.getValue() == null) {
            checkoutError.setText("⚠ Vui lòng chọn phương thức thanh toán.");
            return;
        }
        new Alert(Alert.AlertType.INFORMATION,
                "✅ Đặt hàng thành công!\nChúng tôi sẽ xác nhận trong vòng 24 giờ.",
                ButtonType.OK).showAndWait();
    }

    @FXML
    private void goBack() {
        // Navigate back — handled by parent controller
        addressField.getScene().getWindow().hide();
    }
}
