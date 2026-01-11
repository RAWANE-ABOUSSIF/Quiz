package com.gestionquiz.controllers;

import com.gestionquiz.models.Quiz;
import com.gestionquiz.models.Utilisateur;
import com.gestionquiz.services.QuizService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class DashboardController {

    @FXML
    private ListView<Quiz> quizListView;

    @FXML
    private Button startQuizButton;

    private Utilisateur currentUser;
    private QuizService quizService = new QuizService();

    public void setUser(Utilisateur user) {
        this.currentUser = user;
    }

    @FXML
    public void initialize() {
        List<Quiz> quizzes = quizService.getAllQuizzes();
        quizListView.getItems().addAll(quizzes);
    }

    @FXML
    private void startQuiz() {
        Quiz selectedQuiz = quizListView.getSelectionModel().getSelectedItem();
        if (selectedQuiz != null) {
            try {
                Stage stage = (Stage) startQuizButton.getScene().getWindow();
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/QuizView.fxml"));
                stage.setScene(new Scene(loader.load()));

                PlayerController playerController = loader.getController();
                playerController.startQuiz(selectedQuiz, currentUser);

                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
