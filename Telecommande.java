package exercice2;

public class Telecommande {
    private Commande commande;

    public void definirCommande(Commande c) {
        this.commande = c;
    }

    public void appuyerBouton() {
        if (commande == null) {
            System.out.println("Aucune commande affectée au bouton.");
            return;
        }
        commande.executer();
    }
}
