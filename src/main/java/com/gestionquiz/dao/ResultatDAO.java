package com.gestionquiz.dao;

import com.gestionquiz.models.Resultat;
import com.gestionquiz.models.Quiz;
import com.gestionquiz.models.Utilisateur;
import com.gestionquiz.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ResultatDAO {

    public void save(Resultat resultat) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(resultat);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void update(Resultat resultat) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(resultat);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void delete(Resultat resultat) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.delete(resultat);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public Resultat findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Resultat.class, id);
        }
    }

    public List<Resultat> findByJoueur(Utilisateur joueur) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Resultat> query = session.createQuery("FROM Resultat WHERE joueur = :joueur", Resultat.class);
            query.setParameter("joueur", joueur);
            return query.list();
        }
    }

    public List<Resultat> findByQuiz(Quiz quiz) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Resultat> query = session.createQuery("FROM Resultat WHERE quiz = :quiz", Resultat.class);
            query.setParameter("quiz", quiz);
            return query.list();
        }
    }
}
