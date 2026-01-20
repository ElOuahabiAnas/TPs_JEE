package org.example.tpmessagerihibernate.DAO;

import jakarta.persistence.*;

@Entity
@Table(name = "Message")
public class Message {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idMessage")
    private int idMessage;

    @Column(name = "idPersonne", nullable = false)
    private int idPersonne;

    @Column(name = "sujet", nullable = false, length = 25)
    private String sujet;

    @Column(name = "contenu", nullable = false, columnDefinition="TEXT")
    private String contenu;

    public Message() {}

    public Message(String sujet, String contenu, int idPersonne) {
        this.sujet = sujet;
        this.contenu = contenu;
        this.idPersonne = idPersonne;
    }

    // Getters et Setters
    public int getIdMessage() {
        return idMessage;
    }

    public void setIdMessage(int idMessage) {
        this.idMessage = idMessage;
    }

    public int getIdPersonne() {
        return idPersonne;
    }

    public void setIdPersonne(int idPersonne) {
        this.idPersonne = idPersonne;
    }

    public String getSujet() {
        return sujet;
    }

    public void setSujet(String sujet) {
        this.sujet = sujet;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    @Override
    public String toString() {
        return "Message{idMessage=" + idMessage + ", sujet='" + sujet + "', contenu='" + contenu + "', idPersonne=" + idPersonne + "}";
    }
}
