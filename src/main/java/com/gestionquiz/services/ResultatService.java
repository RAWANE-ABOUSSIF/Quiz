package com.gestionquiz.services;

import com.gestionquiz.dao.ResultatDAO;
import com.gestionquiz.models.Resultat;
import com.gestionquiz.models.Quiz;
import com.gestionquiz.models.Utilisateur;

import java.util.List;

public class ResultatService {

    private ResultatDAO resultatDAO = new ResultatDAO();

    public void addResultat(Resultat resultat) {
        resultatDAO.save(resultat);
    }

    public void updateResultat(Resultat resultat) {
        resultatDAO.update(resultat);
    }

    public List<Resultat> getResultatsByJoueur(Utilisateur joueur) {
        return resultatDAO.findByJoueur(joueur);
    }

    public List<Resultat> getResultatsByQuiz(Quiz quiz) {
        return resultatDAO.findByQuiz(quiz);
    }
}
