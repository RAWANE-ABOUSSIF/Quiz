package com.gestionquiz.models;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "resultat")
public class Resultat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name="joueur_id", nullable = false)
    private Utilisateur joueur;

    @ManyToOne
    @JoinColumn(name="quiz_id", nullable = false)
    private Quiz quiz;

    @Column(nullable = false)
    private int score;

    @Column(name="total_questions", nullable = false)
    private int totalQuestions;

    @Column(name="temps_utilise")
    private Integer tempsUtilise; // secondes

    @Column(name="date_passage")
    private LocalDateTime datePassage = LocalDateTime.now();

    public Resultat() {}

    public Resultat(Utilisateur joueur, Quiz quiz, int score, int totalQuestions, Integer tempsUtilise) {
        this.joueur = joueur;
        this.quiz = quiz;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.tempsUtilise = tempsUtilise;
    }

    // Getters & Setters
    public int getId() { return id; }
    public Utilisateur getJoueur() { return joueur; }
    public void setJoueur(Utilisateur joueur) { this.joueur = joueur; }
    public Quiz getQuiz() { return quiz; }
    public void setQuiz(Quiz quiz) { this.quiz = quiz; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public int getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }
    public Integer getTempsUtilise() { return tempsUtilise; }
    public void setTempsUtilise(Integer tempsUtilise) { this.tempsUtilise = tempsUtilise; }
    public LocalDateTime getDatePassage() { return datePassage; }
    public void setDatePassage(LocalDateTime datePassage) { this.datePassage = datePassage; }
}
