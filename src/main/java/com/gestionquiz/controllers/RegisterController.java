package com.gestionquiz.controllers;

import com.gestionquiz.models.Utilisateur;
import com.gestionquiz.services.UserService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;

public class RegisterController {

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private ComboBox<String> roleComboBox;
    @FXML private Label errorLabel;
    @FXML private ImageView logoView;

    private final UserService userService = new UserService(); // ✅ MANQUAIT

    @FXML
    public void initialize() {
        try (InputStream stream = getClass().getResourceAsStream("/images/logo.png")) {
            if (stream != null) {
                logoView.setImage(new Image(stream));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        roleComboBox.getItems().addAll("JOUEUR", "ADMIN");
        roleComboBox.setValue("JOUEUR");
    }

    @FXML
    public void handleRegister() {

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        String role = roleComboBox.getValue();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            errorLabel.setText("❌ Veuillez remplir tous les champs");
            return;
        }

        if (!password.equals(confirmPassword)) {
            errorLabel.setText("❌ Les mots de passe ne correspondent pas");
            return;
        }

        // ✅ APPEL RÉEL À LA BASE
        Utilisateur user = userService.register(
                name,
                email,
                password,
                role
        );

        try {
            Stage stage = (Stage) nameField.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/Dashboard.fxml"));
            stage.setScene(new Scene(loader.load()));

            DashboardController dashboardController = loader.getController();
            dashboardController.setUser(user);

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("❌ Impossible de charger le dashboard");
        }
    }

    @FXML
    public void handleBackToLogin() {
        try {
            Stage stage = (Stage) nameField.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/LoginView.fxml"));
            stage.setScene(new Scene(loader.load()));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("❌ Impossible de retourner au login");
        }
    }

    private void clearFields() {
        nameField.clear();
        emailField.clear();
        passwordField.clear();
        confirmPasswordField.clear();
    }
}
