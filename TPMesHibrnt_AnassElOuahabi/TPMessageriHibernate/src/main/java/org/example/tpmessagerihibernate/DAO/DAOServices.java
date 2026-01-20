package org.example.tpmessagerihibernate.DAO;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class DAOServices {

    public static List<Message> getPublicMessages() {
        List<Message> messages = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Message WHERE idPersonne = 1";
            Query<Message> query = session.createQuery(hql, Message.class);
            messages = query.list();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return messages;
    }



    public static List<String> getPublicSubjects() {
        List<String> sujets = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT m.sujet FROM Message m WHERE idPersonne = 1";
            Query<String> query = session.createQuery(hql, String.class);
            sujets = query.list();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sujets;
    }

    public static List<Message> getUserMessages(int idPersonne) {
        List<Message> messages = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Message WHERE idPersonne = :idPersonne";
            Query<Message> query = session.createQuery(hql, Message.class);
            query.setParameter("idPersonne", idPersonne);
            messages = query.list();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return messages;
    }

    public static boolean registerUser(String nom, String prenom, String motDePasse) {
        Transaction transaction = null;
        boolean result = false;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Personne personne = new Personne(nom, prenom, motDePasse); // 👈 déjà haché !
            session.save(personne);
            transaction.commit();
            result = true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
        return result;
    }


    public static List<Personne> getAllPersonnes() {
        List<Personne> personnes = new ArrayList<>();
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Personne";
            Query<Personne> query = session.createQuery(hql, Personne.class);
            personnes = query.list();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return personnes;
    }

    public static Personne getUserByCredentials(String nom, String prenom, String motDePasse) {
        Personne utilisateur = null;
        System.out.println("Rechercheeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeeee avec : " + nom + " | " + prenom + " | " + motDePasse);
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Personne WHERE nom = :nom AND prenom = :prenom AND motDePasse = :motDePasse"; // HQL avec paramètres
            Query<Personne> query = session.createQuery(hql, Personne.class);
            query.setParameter("nom", nom);
            query.setParameter("prenom", prenom);
            query.setParameter("motDePasse", motDePasse);
            utilisateur = query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return utilisateur;
    }

}
