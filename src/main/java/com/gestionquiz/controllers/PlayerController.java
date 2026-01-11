package com.gestionquiz.controllers;

import com.gestionquiz.models.Proposition;
import com.gestionquiz.models.Question;
import com.gestionquiz.models.Quiz;
import com.gestionquiz.models.Utilisateur;
import com.gestionquiz.services.QuestionService;
import com.gestionquiz.services.ResultatService;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Duration;

import java.util.List;

public class PlayerController {

    @FXML private Label quizTitleLabel;
    @FXML private Label questionLabel;
    @FXML private RadioButton prop1;
    @FXML private RadioButton prop2;
    @FXML private RadioButton prop3;
    @FXML private RadioButton prop4;
    @FXML private Label timerLabel;

    private QuestionService questionService = new QuestionService();
    private ResultatService resultatService = new ResultatService();

    private Quiz currentQuiz;
    private List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;
    private Timeline timeline;
    private int timeLeft;

    private ToggleGroup toggleGroup = new ToggleGroup();
    private Utilisateur currentUser;

    @FXML
    public void initialize() {
        prop1.setToggleGroup(toggleGroup);
        prop2.setToggleGroup(toggleGroup);
        prop3.setToggleGroup(toggleGroup);
        prop4.setToggleGroup(toggleGroup);
    }

    public void startQuiz(Quiz quiz, Utilisateur user) {
        currentQuiz = quiz;
        currentUser = user;
        quizTitleLabel.setText(quiz.getTitre());
        questions = questionService.getQuestionsByQuiz(quiz);
        showQuestion();
    }

    private void showQuestion() {
        if (currentIndex >= questions.size()) {
            finishQuiz();
            return;
        }

        Question q = questions.get(currentIndex);
        questionLabel.setText(q.getEnonce());

        List<Proposition> props = q.getPropositions();
        prop1.setText(props.get(0).getTexte());
        prop2.setText(props.get(1).getTexte());
        prop3.setText(props.get(2).getTexte());
        prop4.setText(props.get(3).getTexte());

        timeLeft = q.getTempsLimite();
        timerLabel.setText(String.valueOf(timeLeft));
        if (timeline != null) timeline.stop();

        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            timeLeft--;
            timerLabel.setText(String.valueOf(timeLeft));
            if (timeLeft <= 0) nextQuestion();
        }));
        timeline.setCycleCount(timeLeft);
        timeline.play();
    }

    @FXML
    private void nextQuestion() {
        Question q = questions.get(currentIndex);
        RadioButton selected = (RadioButton) toggleGroup.getSelectedToggle();
        if (selected != null) {
            List<Proposition> props = q.getPropositions();
            for (Proposition p : props) {
                if (p.getTexte().equals(selected.getText()) && p.isCorrecte()) {
                    score++;
                    break;
                }
            }
        }
        currentIndex++;
        showQuestion();
    }

    private void finishQuiz() {
        if (timeline != null) timeline.stop();
        resultatService.addResultat(new com.gestionquiz.models.Resultat(currentUser, currentQuiz, score, questions.size(), 0));
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Quiz terminé ! Score: " + score + "/" + questions.size());
        alert.showAndWait();
    }
}
