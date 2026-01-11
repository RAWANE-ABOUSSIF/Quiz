package com.gestionquiz.services;

import com.gestionquiz.dao.QuizDAO;
import com.gestionquiz.models.Quiz;
import com.gestionquiz.models.Utilisateur;

import java.util.List;

public class QuizService {

    private QuizDAO quizDAO = new QuizDAO();

    public void createQuiz(Quiz quiz) {
        quizDAO.save(quiz);
    }

    public void updateQuiz(Quiz quiz) {
        quizDAO.update(quiz);
    }

    public void deleteQuiz(Quiz quiz) {
        quizDAO.delete(quiz);
    }

    public List<Quiz> getAllQuizzes() {
        return quizDAO.findAll();
    }

    public List<Quiz> getQuizzesByAdmin(Utilisateur admin) {
        return quizDAO.findByAdmin(admin);
    }
}
