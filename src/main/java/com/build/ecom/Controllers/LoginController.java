package com.build.ecom.Controllers;

import com.build.ecom.Views.ViewFactory;
import com.build.ecom.Models.User;
import com.build.ecom.Services.SessionService;
import com.build.ecom.Services.UserService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {

    // --- Login Form ---
    @FXML private VBox loginForm;
    @FXML private TextField loginEmail;
    @FXML private PasswordField loginPassword;
    @FXML private ComboBox<String> roleCombo;
    @FXML private Label loginError;

    // --- Register Form ---
    @FXML private VBox registerForm;
    @FXML private TextField regName;
    @FXML private TextField regEmail;
    @FXML private PasswordField regPassword;
    @FXML private ComboBox<String> regRoleCombo;
    @FXML private Label regError;

    // --- Tab buttons ---
    @FXML private Button btnTabLogin;
    @FXML private Button btnTabRegister;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        roleCombo.getItems().addAll("BIDDER", "SELLER", "ADMIN");
        roleCombo.getSelectionModel().selectFirst();

        regRoleCombo.getItems().addAll("BIDDER", "SELLER");
        regRoleCombo.getSelectionModel().selectFirst();
    }

    // ---- Tab switching ----
    @FXML
    private void switchToLogin() {
        loginForm.setVisible(true);
        loginForm.setManaged(true);
        registerForm.setVisible(false);
        registerForm.setManaged(false);
        btnTabLogin.getStyleClass().add("tab-selector-btn-active");
        btnTabRegister.getStyleClass().remove("tab-selector-btn-active");
    }

    @FXML
    private void switchToRegister() {
        loginForm.setVisible(false);
        loginForm.setManaged(false);
        registerForm.setVisible(true);
        registerForm.setManaged(true);
        btnTabRegister.getStyleClass().add("tab-selector-btn-active");
        btnTabLogin.getStyleClass().remove("tab-selector-btn-active");
    }

    // ---- Login Handler ----
    @FXML
    private void handleLogin() {
        String email = loginEmail.getText().trim();
        String password = loginPassword.getText();
        String role = roleCombo.getValue();

        if (email.isEmpty() || password.isEmpty() || role == null) {
            loginError.setText("⚠ Vui lòng điền đầy đủ thông tin.");
            return;
        }

        try {
            User user = UserService.login(email, password, role);
            if (user == null) {
                loginError.setText("❌ Email, mật khẩu hoặc vai trò không đúng.");
                return;
            }

            SessionService.setCurrentUser(user);

            // Route based on role
            switch (user.getRole()) {
                case "ADMIN"  -> ViewFactory.getInstance().showAdmin();
                case "SELLER",
                     "BIDDER" -> ViewFactory.getInstance().showClient();
                default       -> loginError.setText("❌ Vai trò không hợp lệ.");
            }

        } catch (Exception e) {
            loginError.setText("❌ Lỗi hệ thống: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ---- Register Handler ----
    @FXML
    private void handleRegister() {
        String name     = regName.getText().trim();
        String email    = regEmail.getText().trim();
        String password = regPassword.getText();
        String role     = regRoleCombo.getValue();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || role == null) {
            regError.setText("⚠ Vui lòng điền đầy đủ thông tin.");
            return;
        }
        if (password.length() < 6) {
            regError.setText("⚠ Mật khẩu phải ít nhất 6 ký tự.");
            return;
        }

        try {
            boolean ok = UserService.register(name, email, password, role);
            if (ok) {
                regError.setStyle("-fx-text-fill: #2E7D32;");
                regError.setText("✅ Đăng ký thành công! Hãy đăng nhập.");
                // Clear form
                regName.clear();
                regEmail.clear();
                regPassword.clear();
                // Switch back to login after 1s
                new Thread(() -> {
                    try { Thread.sleep(1200); } catch (InterruptedException ignored) {}
                    javafx.application.Platform.runLater(this::switchToLogin);
                }).start();
            } else {
                regError.setText("❌ Email đã được sử dụng.");
            }
        } catch (Exception e) {
            regError.setText("❌ Lỗi: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
