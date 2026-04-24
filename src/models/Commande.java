package models;

import services.BdD;
import java.util.*;

public class Commande {
    private int idCommande;
    private Date dateCommande;
    private List<Ligne> lesLignes;

    public Commande(int idCommande, Date dateCommande) {
        this.idCommande = idCommande;
        this.dateCommande = dateCommande;
        this.lesLignes = new ArrayList<>();
    }

    public void ajouterLigne(Article unArticle, int qteCde) {
        if (getLesLignes() == null) {
            setLesLignes(new ArrayList<Ligne>());
        }
        Ligne uneLigne = new Ligne(unArticle, qteCde);
        this.lesLignes.add(uneLigne);
    }

    public void supprimerLigne(Ligne ligneASupprimer) {
        if (this.lesLignes != null) {
            this.lesLignes.remove(ligneASupprimer);
        }
    }

    public Ligne chercherLigne(int idArticle, BdD bdd) {
        if (this.lesLignes != null) {
            for (Ligne l : this.lesLignes) {
                if (l.getUnArticle().getIdArticle() == idArticle) {
                    return l;
                }
            }
        }
        return null;
    }

    public double valoriserCommande() {
        double total = 0.0;
        if (this.lesLignes != null) {
            for (Ligne l : this.lesLignes) {
                total += (l.getUnArticle().getPrix() * l.getQteCommande());
            }
        }
        return total;
    }

    public int getIdCommande() { return idCommande; }
    public void setIdCommande(int idCommande) { this.idCommande = idCommande; }
    public Date getDateCommande() { return dateCommande; }
    public void setDateCommande(Date dateCommande) { this.dateCommande = dateCommande; }
    public List<Ligne> getLesLignes() { return lesLignes; }
    public void setLesLignes(List<Ligne> lesLignes) { this.lesLignes = lesLignes; }
}