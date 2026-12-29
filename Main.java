package exercice2;

public class Main {
    public static void main(String[] args) {
        Lampe lampe = new Lampe();
        Ventilateur ventilateur = new Ventilateur();
        Televiseur televiseur = new Televiseur();
        Telecommande telecommande = new Telecommande();

        telecommande.definirCommande(new AllumerLampe(lampe));
        telecommande.appuyerBouton();

        telecommande.definirCommande(new EteindreLampe(lampe));
        telecommande.appuyerBouton();

        telecommande.definirCommande(new AllumerVentilateur(ventilateur));
        telecommande.appuyerBouton();

        telecommande.definirCommande(new EteindreVentilateur(ventilateur));
        telecommande.appuyerBouton();

        telecommande.definirCommande(new AllumerTeleviseur(televiseur));
        telecommande.appuyerBouton();
    }
}