package com.gestionquiz.controllers;

import com.gestionquiz.models.Quiz;
import com.gestionquiz.models.Resultat;
import com.gestionquiz.services.ResultatService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.ComboBox;

import java.util.List;

public class StatisticsController {

    @FXML private ComboBox<Quiz> quizComboBox;
    @FXML private BarChart<String, Number> scoreChart;

    private ResultatService resultatService = new ResultatService();

    @FXML
    public void initialize() {
        quizComboBox.setOnAction(e -> updateChart());
    }

    private void updateChart() {
        Quiz selected = quizComboBox.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        List<Resultat> resultats = resultatService.getResultatsByQuiz(selected);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Scores");

        for (Resultat r : resultats) {
            series.getData().add(new XYChart.Data<>(r.getJoueur().getNom(), r.getScore()));
        }

        scoreChart.getData().clear();
        scoreChart.getData().add(series);
    }
}
