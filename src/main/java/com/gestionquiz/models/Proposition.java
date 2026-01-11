package com.gestionquiz.models;

import javax.persistence.*;

@Entity
@Table(name = "proposition")
public class Proposition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name="question_id", nullable = false)
    private Question question;

    @Column(nullable = false)
    private String texte;

    @Column(nullable = false)
    private boolean correcte;

    public Proposition() {}

    public Proposition(Question question, String texte, boolean correcte) {
        this.question = question;
        this.texte = texte;
        this.correcte = correcte;
    }

    // Getters & Setters
    public int getId() { return id; }
    public Question getQuestion() { return question; }
    public void setQuestion(Question question) { this.question = question; }
    public String getTexte() { return texte; }
    public void setTexte(String texte) { this.texte = texte; }
    public boolean isCorrecte() { return correcte; }
    public void setCorrecte(boolean correcte) { this.correcte = correcte; }
}
