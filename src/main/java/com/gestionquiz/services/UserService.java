package com.gestionquiz.services;

import com.gestionquiz.dao.UtilisateurDAO;
import com.gestionquiz.models.Utilisateur;

import java.time.LocalDateTime;

public class UserService {

    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    // Login
    public Utilisateur login(String email, String motDePasse) {
        Utilisateur user = utilisateurDAO.findByEmail(email);
        if (user != null && user.getPassword().equals(motDePasse)) {
            return user;
        }
        return null;
    }

    // Register
    public Utilisateur register(String nom, String email, String motDePasse, String role) {
        // Crée un nouvel utilisateur
        Utilisateur user = new Utilisateur(nom, email, motDePasse, role);
        utilisateurDAO.save(user);
        return user;
    }

    // Find all
    public java.util.List<Utilisateur> getAllUsers() {
        return utilisateurDAO.findAll();
    }
}
