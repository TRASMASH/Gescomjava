package models;

import java.util.*;

public class Representant {
    private int idRepresentant;
    private String prenom;
    private String nom;
    private double caRepresentant;
    private List<Client> lesClients;

    public Representant(int idRepresentant, String prenom, String nom, List<Client> lesClients) {
        this.idRepresentant = idRepresentant;
        this.prenom = prenom;
        this.nom = nom;
        this.lesClients = lesClients;
        this.caRepresentant = 0.0;
    }

    public Client getClientById(int idClient) {
        if (this.lesClients != null) {
            for (Client c : this.lesClients) {
                if (c.getIdClient() == idClient) {
                    return c;
                }
            }
        }
        return null;
    }

    public int getIdRepresentant() { return idRepresentant; }
    public void setIdRepresentant(int idRepresentant) { this.idRepresentant = idRepresentant; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public double getCaRepresentant() { return caRepresentant; }
    public void setCaRepresentant(double caRepresentant) { this.caRepresentant = caRepresentant; }
    public List<Client> getLesClients() { return lesClients; }
    public void setLesClients(List<Client> lesClients) { this.lesClients = lesClients; }
}