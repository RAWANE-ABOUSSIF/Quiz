package com.gestionquiz.services;

import com.gestionquiz.dao.QuestionDAO;
import com.gestionquiz.models.Question;
import com.gestionquiz.models.Quiz;

import java.util.List;

public class QuestionService {

    private QuestionDAO questionDAO = new QuestionDAO();

    public void addQuestion(Question question) {
        questionDAO.save(question);
    }

    public void updateQuestion(Question question) {
        questionDAO.update(question);
    }

    public void deleteQuestion(Question question) {
        questionDAO.delete(question);
    }

    public List<Question> getQuestionsByQuiz(Quiz quiz) {
        return questionDAO.findByQuiz(quiz);
    }
}
