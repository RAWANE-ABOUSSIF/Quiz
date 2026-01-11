package com.gestionquiz.controllers;

import com.gestionquiz.models.Proposition;
import com.gestionquiz.models.Question;
import com.gestionquiz.models.Quiz;
import com.gestionquiz.services.PropositionService;
import com.gestionquiz.services.QuestionService;
import com.gestionquiz.services.QuizService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;

import java.io.File;

public class AdminController {

    // ======================= QUIZ =======================
    @FXML private TextField quizTitleField;
    @FXML private TextField quizDurationField;

    // ======================= QUESTION =======================
    @FXML private TextField questionField;
    @FXML private TextField timeField;

    // ======================= PROPOSITIONS =======================
    @FXML private TextField answerAField;
    @FXML private TextField answerBField;
    @FXML private TextField answerCField;
    @FXML private TextField answerDField;

    @FXML private ComboBox<String> correctAnswerBox;

    // ======================= IMAGE =======================
    @FXML private ImageView questionImageView;

    // ======================= LISTE + STATUS =======================
    @FXML private ListView<Question> questionsListView;
    @FXML private Label statusLabel;

    // ======================= SERVICES =======================
    private final QuizService quizService = new QuizService();
    private final QuestionService questionService = new QuestionService();
    private final PropositionService propositionService = new PropositionService();

    private final ObservableList<Question> questionList = FXCollections.observableArrayList();

    private Quiz currentQuiz;
    private String selectedImagePath;

    // ======================= INITIALISATION =======================
    @FXML
    public void initialize() {
        questionsListView.setItems(questionList);
        correctAnswerBox.getItems().addAll("A", "B", "C", "D");
    }

    // ======================= CRÉER QUIZ =======================
    @FXML
    private void createQuiz() {
        try {
            String title = quizTitleField.getText().trim();
            int duration = Integer.parseInt(quizDurationField.getText().trim());

            currentQuiz = new Quiz(title, duration, null); // admin null temporaire
            quizService.createQuiz(currentQuiz);

            statusLabel.setText("✅ Quiz créé avec succès");

        } catch (Exception e) {
            statusLabel.setText("❌ Erreur lors de la création du quiz");
        }
    }

    // ======================= AJOUTER QUESTION =======================
    @FXML
    private void handleAddQuestion() {

        if (currentQuiz == null) {
            statusLabel.setText("❌ Créez d'abord un quiz");
            return;
        }

        try {
            String enonce = questionField.getText();
            int temps = Integer.parseInt(timeField.getText());

            Question question = new Question(
                    currentQuiz,
                    enonce,
                    selectedImagePath,
                    temps
            );

            questionService.addQuestion(question);
            questionList.add(question);

            // Propositions
            addProposition(question, answerAField.getText(), "A");
            addProposition(question, answerBField.getText(), "B");
            addProposition(question, answerCField.getText(), "C");
            addProposition(question, answerDField.getText(), "D");

            clearFields();
            statusLabel.setText("✅ Question ajoutée");

        } catch (Exception e) {
            statusLabel.setText("❌ Erreur lors de l'ajout");
        }
    }

    // ======================= AJOUTER PROPOSITION =======================
    private void addProposition(Question q, String texte, String lettre) {
        boolean correct = lettre.equals(correctAnswerBox.getValue());
        if (texte != null && !texte.isEmpty()) {
            Proposition p = new Proposition(q, texte, correct);
            propositionService.addProposition(p);
        }
    }

    // ======================= IMAGE =======================
    @FXML
    private void handleSelectImage() {
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg")
        );

        File file = chooser.showOpenDialog(null);
        if (file != null) {
            selectedImagePath = file.getAbsolutePath();
            questionImageView.setImage(new Image(file.toURI().toString()));
        }
    }

    // ======================= UTIL =======================
    private void clearFields() {
        questionField.clear();
        timeField.clear();
        answerAField.clear();
        answerBField.clear();
        answerCField.clear();
        answerDField.clear();
        correctAnswerBox.setValue(null);
        questionImageView.setImage(null);
        selectedImagePath = null;
    }
}
