package com.gestionquiz.controllers;

import com.gestionquiz.models.Utilisateur;
import com.gestionquiz.services.UserService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;

public class LoginController {

    @FXML private ImageView logoView;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private final UserService userService = new UserService();

    @FXML
    public void initialize() {
        try (InputStream stream = getClass().getResourceAsStream("/images/logo.png")) {
            if (stream != null) {
                logoView.setImage(new Image(stream));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ============================
    // LOGIN
    // ============================
    @FXML
    private void handleLogin() {
        String email = emailField.getText();
        String password = passwordField.getText();

        Utilisateur user = userService.login(email, password);
        if (user == null) {
            errorLabel.setText("❌ Email ou mot de passe incorrect");
            return;
        }

        try {
            Stage stage = (Stage) emailField.getScene().getWindow();
            FXMLLoader loader;
            if (user.getRole().equalsIgnoreCase("ADMIN")) {
                loader = new FXMLLoader(getClass().getResource("/views/AdminDashboard.fxml"));
            } else {
                loader = new FXMLLoader(getClass().getResource("/views/PlayerDashboard.fxml"));
            }
            stage.setScene(new Scene(loader.load()));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("❌ Impossible de charger le tableau de bord");
        }
    }

    // ============================
    // REGISTER
    // ============================
    @FXML
    private void handleRegister() {
        // Ici, tu peux ouvrir la vue d'inscription ou afficher un message temporaire
        System.out.println("Bouton Register cliqué !");
        // Par exemple, si tu as une vue RegisterView.fxml :
        try {
            Stage stage = (Stage) emailField.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/RegisterView.fxml"));
            stage.setScene(new Scene(loader.load()));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("❌ Impossible d'ouvrir la page d'inscription");
        }
    }
}
