package models;

import java.util.*;

public class Client {
    private int idClient;
    private String raisonSociale;
    private double caClient;
    private Categorie uneCategorie;
    private List<Commande> lesCommandes;

    public Client(int idClient, String raisonSociale, Categorie uneCategorie) {
        this.idClient = idClient;
        this.raisonSociale = raisonSociale;
        this.uneCategorie = uneCategorie;
        this.caClient = 0.0;
        this.lesCommandes = new ArrayList<>();
    }

    public void ajouterCommande(Commande uneCommande) {
        if (getLesCommandes() == null){
            setLesCommandes(new ArrayList<Commande>());
        }
        if (!getLesCommandes().contains(uneCommande)) {
            this.lesCommandes.add(uneCommande);
        }
    }

    public void cumulCA() {
        this.caClient = 0.0;
        if (this.lesCommandes != null) {
            for (Commande c : this.lesCommandes) {
                this.caClient += c.valoriserCommande();
            }
        }
    }

    public Commande getCommandeById(int idCommande) {
        if (this.lesCommandes != null) {
            for (Commande c : this.lesCommandes) {
                if (c.getIdCommande() == idCommande) {
                    return c;
                }
            }
        }
        return null;
    }

    public void supprimerCommande(Commande uneCommande) {
        if (this.lesCommandes != null) {
            this.lesCommandes.remove(uneCommande);
        }
    }

    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }
    public String getRaisonSociale() { return raisonSociale; }
    public void setRaisonSociale(String raisonSociale) { this.raisonSociale = raisonSociale; }
    public double getCaClient() { return caClient; }
    public void setCaClient(double caClient) { this.caClient = caClient; }
    public Categorie getUneCategorie() { return uneCategorie; }
    public void setUneCategorie(Categorie uneCategorie) { this.uneCategorie = uneCategorie; }
    public static List<Commande> getLesCommandes() { return lesCommandes; }
    public void setLesCommandes(List<Commande> lesCommandes) { this.lesCommandes = lesCommandes; }
}