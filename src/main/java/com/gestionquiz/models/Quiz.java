package com.gestionquiz.models;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "quiz")
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String titre;

    @Column(name="duree_totale", nullable = false)
    private int dureeTotale; // en secondes

    @ManyToOne
    @JoinColumn(name = "admin_id", nullable = false)
    private Utilisateur admin;

    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL)
    private List<Question> questions;

    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL)
    private List<Resultat> resultats;

    public Quiz() {}

    public Quiz(String titre, int dureeTotale, Utilisateur admin) {
        this.titre = titre;
        this.dureeTotale = dureeTotale;
        this.admin = admin;
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public int getDureeTotale() { return dureeTotale; }
    public void setDureeTotale(int dureeTotale) { this.dureeTotale = dureeTotale; }
    public Utilisateur getAdmin() { return admin; }
    public void setAdmin(Utilisateur admin) { this.admin = admin; }
    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
    public List<Resultat> getResultats() { return resultats; }
    public void setResultats(List<Resultat> resultats) { this.resultats = resultats; }
}
