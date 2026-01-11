package com.gestionquiz.services;

import com.gestionquiz.dao.PropositionDAO;
import com.gestionquiz.models.Proposition;

import java.util.List;

public class PropositionService {

    private PropositionDAO propositionDAO;

    public PropositionService() {
        this.propositionDAO = new PropositionDAO();
    }

    // Ajouter une proposition
    public void addProposition(Proposition proposition) {
        propositionDAO.save(proposition);
    }

    // Mettre à jour une proposition
    public void updateProposition(Proposition proposition) {
        propositionDAO.update(proposition);
    }

    // Supprimer une proposition
    public void deleteProposition(Proposition proposition) {
        propositionDAO.delete(proposition);
    }

    // Chercher une proposition par son ID
    public Proposition getPropositionById(int id) {
        return propositionDAO.findById(id);
    }

    // Lister toutes les propositions
    public List<Proposition> getAllPropositions() {
        return propositionDAO.findAll();
    }
}
