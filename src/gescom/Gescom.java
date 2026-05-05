package gescom;

import models.*;
import services.*;
//import utilitaires.Clavier;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Gescom {

    static BdD bdd;

    public static void main(String[] args) {
        bdd = new BdD();
        Representant unRepresentant = new Representant(100, "Paul", "Auchon", bdd.getClientsBdD());
        int choix = menu();
        while (choix != 0) {
            switch (choix) {
                case 1:
                    listerClients(unRepresentant);
                    break;
                case 2:
                    afficherArticlesCommandes(unRepresentant);
                    break;
                case 3:
                    rechercherCommande(unRepresentant);
                    break;
                case 4:
                    ajouterCommande(unRepresentant);
                    afficherCommandesClient(unRepresentant);
                    break;
                case 5:
                    supprimerCommande(unRepresentant);
                    listerClients(unRepresentant);
                    break;
                case 6:
                    supprimerLigne(unRepresentant);
                    break;
                case 7:
                    afficherCaClient(unRepresentant);
                    break;
                case 8:
                    afficherCaClients(unRepresentant);
                    break;
                case 9:
                    topVentes(unRepresentant);
            }
            choix = menu();
        }
    }

    private static int menu() {
        System.out.println("\nMenu général");
        System.out.println("1..Lister les clients et leurs commandes");
        System.out.println("2..Liste des articles commandés");
        System.out.println("3..Rechercher une commande");
        System.out.println("4..Ajouter une commande");
        System.out.println("5..Supprimer une commande");
        System.out.println("6..Supprimer une ligne d'une commande");
        System.out.println("7..Afficher le CA d'un client");
        System.out.println("8..Afficher le CA de tous les clients");
        System.out.println("9..Afficher le top ventes");
        System.out.println("0..Quitter");

        Scanner sc = new Scanner(System.in);
        System.out.print("Votre choix : ");
        int choix = sc.nextInt();
        return choix;
    }

    private static void topVentes(Representant unRepresentant) {
        List<Article> lesArticle = new ArrayList<>();
        if (unRepresentant.getLesClients() !=null ){
            for (Client client : unRepresentant.getLesClients()) {
                if (client.getLesCommandes() != null) {
                    for (Commande cmd : Client.getLesCommandes()){
                        if (cmd.getLesLignes() != null) {
                            for (Ligne l : cmd.getLesLignes())
                                Article art = l.getUnArticle();
                            if ()

                        }
                    }
                }
            }
        }

    }
    private static void afficherCaClient(Representant unRepresentant) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Saisir l'id du client : ");
        int idClient = sc.nextInt();
        Client c = unRepresentant.getClientById(idClient);

        if (c != null) {
            c.cumulCA();
            System.out.println("Le CA du client " + c.getRaisonSociale() + " est de : " + c.getCaClient() + " €");
        } else {
            System.out.println("Client inexistant");
        }
    }

    private static void afficherCommandesClient(Representant unRepresentant) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Saisir l'id du client : ");
        int idClient = sc.nextInt();
        Client c = unRepresentant.getClientById(idClient);

        if (c != null) {
            if (c.getLesCommandes() != null && !c.getLesCommandes().isEmpty()) {
                System.out.println("Commandes du client " + c.getRaisonSociale() + " :");
                for (Commande cmd : c.getLesCommandes()) {
                    afficherCommande(cmd);
                }
            } else {
                System.out.println("Aucune commande pour ce client.");
            }
        } else {
            System.out.println("Client inexistant");
        }
    }

    private static void listerClients(Representant unRepresentant) {
        System.out.println("Liste des clients et de leurs commandes");
        if (unRepresentant.getLesClients() != null) {
            for (Client c : unRepresentant.getLesClients()) {
                System.out.println(c.getIdClient() + " " + c.getRaisonSociale());
                if (c.getLesCommandes() != null) {
                    for (Commande cmd : c.getLesCommandes()) {
                        afficherCommande(cmd);
                    }
                }
            }
        }
    }

    private static void supprimerCommande(Representant unRepresentant) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Saisir le n° de la commande à supprimer : ");
        int idCmd = sc.nextInt();
        boolean trouve = false;

        if (unRepresentant.getLesClients() != null) {
            for (Client c : unRepresentant.getLesClients()) {
                Commande cmd = c.getCommandeById(idCmd);
                if (cmd != null) {
                    c.supprimerCommande(cmd);
                    System.out.println("Commande supprimée avec succès.");
                    trouve = true;
                    break;
                }
            }
        }
        if (!trouve) System.out.println("Commande introuvable.");
    }

    private static void afficherArticlesCommandes(Representant unRepresentant) {
        System.out.println("Liste des articles commandés");
        List<Article> articlesCommandes = new ArrayList<>();
        if (unRepresentant.getLesClients() != null) {
            for (Client c : unRepresentant.getLesClients()) {
                if (c.getLesCommandes() != null) {
                    for (Commande cmd : c.getLesCommandes()) {
                        if (cmd.getLesLignes() != null) {
                            for (Ligne l : cmd.getLesLignes()) {
                                Article art = l.getUnArticle();
                                if (!articlesCommandes.contains(art)) {
                                    articlesCommandes.add(art);
                                    afficherArticle(art);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static void afficherArticle(Article unArticle) {
        if (unArticle != null) {
            System.out.println("Article : " + unArticle.getIdArticle() + " " + unArticle.getDesignation() +
                    " ,Famille : " + unArticle.getUneFamille().getLibFamille() +
                    " , TVA : " + unArticle.getUneTva().getTauxTva());
        }
    }

    private static void afficherCaClients(Representant unRepresentant) {
        System.out.println("Liste des CA des clients");
        if (unRepresentant.getLesClients() != null) {
            for (Client c : unRepresentant.getLesClients()) {
                c.cumulCA();
                System.out.println(c.getIdClient() + " " + c.getRaisonSociale() + " CA : " + c.getCaClient());
            }
        }
    }

    private static void rechercherCommande(Representant unRepresentant) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N° client : ");
        int idClient = sc.nextInt();
        Client c = unRepresentant.getClientById(idClient);

        if (c != null) {
            System.out.print("N° commande : ");
            int idCmd = sc.nextInt();
            Commande cmd = c.getCommandeById(idCmd);
            if (cmd != null) {
                afficherCommande(cmd);
            } else {
                System.out.println("Commande inexistante.");
            }
        } else {
            System.out.println("Client inexistant.");
        }
    }

    private static void supprimerLigne(Representant unRepresentant) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N° client : ");
        int idClient = sc.nextInt();
        Client c = unRepresentant.getClientById(idClient);

        if (c != null) {
            System.out.print("N° commande : ");
            int idCmd = sc.nextInt();
            Commande cmd = c.getCommandeById(idCmd);
            if (cmd != null) {
                System.out.print("N° article à supprimer : ");
                int idArt = sc.nextInt();
                Ligne l = cmd.chercherLigne(idArt, bdd);
                if (l != null) {
                    cmd.supprimerLigne(l);
                    System.out.println("Ligne supprimée avec succès.");
                } else {
                    System.out.println("L'article ne figure pas dans cette commande.");
                }
            } else {
                System.out.println("Commande inexistante.");
            }
        } else {
            System.out.println("Client inexistant.");
        }
    }

    private static void ajouterCommande(Representant unRepresentant) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N° client : ");
        int idClient = sc.nextInt();
        Client c = unRepresentant.getClientById(idClient);

        if (c != null) {
            System.out.print("N° de la nouvelle commande : ");
            int idCmd = sc.nextInt();
            System.out.print("Date de commande (dd/MM/yyyy) : ");
            String dateStr = sc.next();

            java.util.Date dateCmd = utilitaires.Outils.stringToDate(dateStr);
            Commande cmd = new Commande(idCmd, dateCmd);
            c.ajouterCommande(cmd);

            System.out.print("N° article à ajouter à la commande : ");
            int idArt = sc.nextInt();
            System.out.print("Quantité commandée : ");
            int qte = sc.nextInt();

            Article art = bdd.getArticleBdD(idArt);
            if(art != null) {
                cmd.ajouterLigne(art, qte);
                System.out.println("Commande créée et ligne ajoutée.");
            } else {
                System.out.println("Article inexistant. La commande a été créée vide.");
            }
        } else {
            System.out.println("Client inexistant.");
        }
    }

    private static void afficherCommande(Commande uneCommande) {
        if (uneCommande != null) {
            System.out.println("Commande : " + uneCommande.getIdCommande() + " du : " + utilitaires.Outils.dateToString(uneCommande.getDateCommande()));

            if (uneCommande.getLesLignes() != null) {
                for (Ligne l : uneCommande.getLesLignes()) {
                    System.out.println("        " + l.getUnArticle().getIdArticle() + " " + l.getUnArticle().getDesignation() + ", quantité : " + l.getQteCommande());
                }
            }
        }
    }
}